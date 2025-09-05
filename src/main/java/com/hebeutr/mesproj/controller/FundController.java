package com.hebeutr.mesproj.controller;


import com.hebeutr.mesproj.dto.MemberGet;
import com.hebeutr.mesproj.dto.roleDto;
import com.hebeutr.mesproj.dto.roleDto2;
import com.hebeutr.mesproj.mapper.MemberMapper;
import com.hebeutr.mesproj.mapper.RoleMapper;
import com.hebeutr.mesproj.model.FundRequest;
import com.hebeutr.mesproj.model.Member;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.service.FundRequestService;
import com.hebeutr.mesproj.service.MemberService;
import com.hebeutr.mesproj.service.PermissionService;
import com.hebeutr.mesproj.service.RoleService;
import com.hebeutr.mesproj.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api/fund")
public class FundController {
//资金组为7
    @Autowired
    RoleMapper roleMapper;

    @Autowired
    RoleService roleService;

    @Autowired
    MemberMapper memberMapper;
    @Autowired
    FundRequestService fundRequestService;


    @Autowired
    PermissionService permissionService;

    @Autowired
    private MemberService memberService;

    public int string2type(String str) {
        switch (str) {
            case "projectGroup":
                return 1;

        }
        return 0;
    }


    @GetMapping("/1/Role")
    public Result getRole(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Map<String,Object> claims = JwtUtil.parseToken(token);
        int employeeId = (int) claims.get("id");

        // 正则表达式匹配/api/后面直到最后一个斜杠之前的所有内容，并用空字符串替换它
        int roleID = memberMapper.getMembersByEmployeeIDAndGroup(employeeId,7,1).getCharacter();
        return roleService.getRoleWithPermissionsById(roleID);
    }
    @PostMapping("/1/addRole")
    public Result addRole( @RequestBody roleDto role) {

        return roleService.insertRole(role,1,7);
    }
    @GetMapping("/1/getRole")
    public Result getRoleList(){

        return roleService.getRoleListByGroupId(1,7);
    }
    @PutMapping("/1/updateRole")
    public Result updateRole( @RequestBody roleDto2 roleDtoGet) {
        return roleService.updateRole(roleDtoGet,1,7);
    }


    @GetMapping("/1/personnelManagement")
    public Result personnelManagement() {
        return memberService.getMembersByGroup(7,1);
    }

    @PostMapping("/1/addMember")
    public Result addMember( @RequestBody MemberGet memberGet) {
        System.out.println("memberGet = " + memberGet);
        Member member = memberGet.toMember();
        member.setForeignID(1);
        member.setType(7);

        return memberService.insertMember(member);
    }

    @PutMapping("/1/updateMember")
    public Result updateMember(@RequestBody Member member) {
        member.setType(1);
        member.setForeignID(7);
        return memberService.updateMember(member);
    }

    /**
     * 删除指定 MemberID 的 Member 记录
     */
    @DeleteMapping("/1/deleteMember/{memberId}")
    public Result deleteMember(@PathVariable int memberId) {

        return memberService.deleteMember(memberId,7,1);
    }

    @GetMapping("/1/getPermission")
    public Result getRole() {
        return permissionService.getPermissionByGroup(7);
    }


    @PutMapping("/1/updateFundApproval")
    public Result updateFundApproval( @RequestBody FundRequest fundRequest, HttpServletRequest request) {

        return fundRequestService.updateFundRequest(fundRequest);
    }

    @GetMapping("/1/fundApprovalStatusList")
    public Result fundApprovalStatusList() {
        return fundRequestService.selectAllFundRequests();
    }


}
