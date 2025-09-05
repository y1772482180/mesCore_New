package com.hebeutr.mesproj.controller;


import com.hebeutr.mesproj.dto.FundRequestDto;
import com.hebeutr.mesproj.dto.MemberGet;
import com.hebeutr.mesproj.dto.roleDto;
import com.hebeutr.mesproj.dto.roleDto2;
import com.hebeutr.mesproj.mapper.MemberMapper;
import com.hebeutr.mesproj.mapper.RoleMapper;
import com.hebeutr.mesproj.model.FundRequest;
import com.hebeutr.mesproj.model.Member;
import com.hebeutr.mesproj.model.Project;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.service.*;
import com.hebeutr.mesproj.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api/business")
public class businessController {
    //商务组为8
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
    @Autowired
    private ProjectService projectService;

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
        int roleID = memberMapper.getMembersByEmployeeIDAndGroup(employeeId,8,1).getCharacter();
        return roleService.getRoleWithPermissionsById(roleID);
    }
    @PostMapping("/1/addRole")
    public Result addRole( @RequestBody roleDto role) {

        return roleService.insertRole(role,1,8);
    }
    @GetMapping("/1/getRole")
    public Result getRoleList(){

        return roleService.getRoleListByGroupId(1,8);
    }
    @PutMapping("/1/updateRole")
    public Result updateRole( @RequestBody roleDto2 roleDtoGet) {
        return roleService.updateRole(roleDtoGet,1,8);
    }


    @GetMapping("/1/personnelManagement")
    public Result personnelManagement() {
        return memberService.getMembersByGroup(8,1);
    }

    @PostMapping("/1/addMember")
    public Result addMember( @RequestBody MemberGet memberGet) {
        System.out.println("memberGet = " + memberGet);
        Member member = memberGet.toMember();
        member.setForeignID(1);
        member.setType(8);

        return memberService.insertMember(member);
    }

    @PutMapping("/1/updateMember")
    public Result updateMember(@RequestBody Member member) {
        member.setType(1);
        member.setForeignID(8);
        return memberService.updateMember(member);
    }

    /**
     * 删除指定 MemberID 的 Member 记录
     */
    @DeleteMapping("/1/deleteMember/{memberId}")
    public Result deleteMember(@PathVariable int memberId) {

        return memberService.deleteMember(memberId,8,1);
    }

    @GetMapping("/1/getPermission")
    public Result getRole() {
        return permissionService.getPermissionByGroup(8);
    }

    @GetMapping("/1/fundApprovalStatusList")
    public Result fundApprovalStatusList() {
        return fundRequestService.selectAllFundRequestsByGroup(8,1);
    }

    @PostMapping("/1/createFundApproval")
    public Result createFundApproval(@RequestBody FundRequestDto fundRequestDto, HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Map<String,Object> claims = JwtUtil.parseToken(token);
        int employeeId = (int) claims.get("id");
        FundRequest fundRequest = new FundRequest();
        fundRequest.setAmount(fundRequestDto.getAmount());
        fundRequest.setPurpose(fundRequestDto.getPurpose());
        fundRequest.setStatus(0);
        fundRequest.setFromType(8);
        fundRequest.setFromId(1);
        fundRequest.setApplicant(employeeId);
        return fundRequestService.insertFundRequest(fundRequest);
    }

    @PutMapping("/1/updateFundApproval")
    public Result updateFundApproval(@RequestBody FundRequest fundRequest, HttpServletRequest request) {
        fundRequest.setFromId(1);
        fundRequest.setFromType(8);
        return fundRequestService.updateFundRequest(fundRequest);
    }
    @PostMapping("/1/addProject")
    public Result addProject(@RequestBody Project project) {
        return projectService.insertProject(project);
    }

    // 更新现有项目
    @PutMapping("/1/updateProject")
    public Result updateProject(@RequestBody Project project) {
        return projectService.updateProject(project);
    }



}
