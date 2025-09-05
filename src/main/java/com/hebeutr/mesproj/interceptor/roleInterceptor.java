package com.hebeutr.mesproj.interceptor;

import com.hebeutr.mesproj.mapper.MemberMapper;
import com.hebeutr.mesproj.mapper.PermissionUrlMapper;
import com.hebeutr.mesproj.mapper.RoleMapper;
import com.hebeutr.mesproj.model.Permission;
import com.hebeutr.mesproj.model.PermissionUrl;
import com.hebeutr.mesproj.model.Role;
import com.hebeutr.mesproj.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Component
public class roleInterceptor implements HandlerInterceptor {

    public int string2type(String str) {
        switch (str) {
            case "projectGroup":
                return 1;

        }
        return 0;
    }

    @Autowired
    private MemberMapper memberMapper;

    @Autowired
    RoleMapper roleMapper;

    @Autowired
    PermissionUrlMapper permissionUrlMapper;
/*
@RequestMapping("/api/projectGroup/{projectGroupId}/123")
public class ProjectGroupController {

    @GetMapping("/{projectGroupId}/123")
 */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        String token = request.getHeader("Authorization");
        Map<String,Object> claims = JwtUtil.parseToken(token);
        int employeeId = (int) claims.get("id");
        String requestURI = request.getRequestURI();
        String quanxian  = requestURI.replaceAll("^/[^/]+/[^/]+/[^/]*/", "");
        quanxian = "/"+ quanxian;
        if (quanxian.equals("/Role")) {
            return true;
        }
        //"/api/projectGroup/{projectGroupId}/123"
        String[] resultArray = requestURI.split("/");
        int type = string2type(resultArray[2]);
        int FID = Integer.parseInt(resultArray[3]);
        System.out.println("resultArray = " + Arrays.toString(resultArray));
        // 正则表达式匹配/api/后面直到最后一个斜杠之前的所有内容，并用空字符串替换它
        ;
        System.out.println("提取后的结果: " + quanxian);
        int roleID = memberMapper.getMembersByEmployeeIDAndGroup(employeeId,type,FID).getCharacter();
        Role role = roleMapper.getRoleById(roleID);
        List<Permission> permissions = role.getPermissions();
        for (Permission permission : permissions) {
            System.out.println("permission = " + permission);

            List<PermissionUrl> permissionUrls = permissionUrlMapper.getPermissionUrlByPermissionId(permission.getId());

            for (PermissionUrl permissionUrl : permissionUrls) {
//                System.out.println("permissionUrl.getUrl() = " + permissionUrl.getUrl());
                System.out.println("permissionUrl = " + permissionUrl);
                if (quanxian.startsWith(permissionUrl.getUrl())) {
                    System.out.println(requestURI);
                    return true;
                }
            }
        }
        System.out.println("权限不足");
        return false;
    }
}
