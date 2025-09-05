package com.hebeutr.mesproj.controller;

import com.hebeutr.mesproj.dto.FundRequestDto;
import com.hebeutr.mesproj.dto.MemberGet;
import com.hebeutr.mesproj.dto.roleDto;
import com.hebeutr.mesproj.dto.roleDto2;
import com.hebeutr.mesproj.mapper.MemberMapper;
import com.hebeutr.mesproj.model.*;
import com.hebeutr.mesproj.service.*;
import com.hebeutr.mesproj.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hebeutr.mesproj.utils.type2int;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class LogisticsteamController {

    public int string2type(String str) {
        switch (str) {
            case "projectGroup":
                return 1;
            case "logisticsteam":
                return 3;
        }
        return 0;
    }

    @Autowired
    private LogisticsteamService logisticsteamService;

    @Autowired
    private MemberMapper memberMapper;
    @Autowired
    private RoleService roleService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private PermissionService permissionService;

    @GetMapping("/logisticsteam/{logisticsteam_id}/getAllLogisticsteam")
    public Result getAllLogisticsteam() {
        return logisticsteamService.getALLLogisticsteam();
    }
    @GetMapping("/logisticsteam/{logisticsteam_id}/getlogisticsteamById")
    public Result getLogisticsteamById(@PathVariable int logisticsteam_id) {
        return logisticsteamService.getLogisticsteamById(logisticsteam_id);
    }

    @PostMapping("/logisticsteam/{logisticsteam_id}/insertLogisticsteam/")
    public Result insertLogisticsteam(@RequestBody Logisticsteam logisticsteam ) {
        return logisticsteamService.insertLogisticsteam(logisticsteam);
    }

    @PutMapping("/logisticsteam/{logisticsteam_id}/updateLogisticsteam/")
    public Result updateLogisticsteam(@RequestBody Logisticsteam logisticsteam) {
        return logisticsteamService.updateLogisticsteam(logisticsteam);
    }

    @DeleteMapping("/logisticsteam/{logisticsteam_id}/deleteLogisticsteam/{delogisticsteam_id}")
    public Result deleteLogisticsteam(@PathVariable int delogisticsteam_id) {
        return logisticsteamService.deleteLogisticsteam(delogisticsteam_id);
    }

    @GetMapping("/logisticsteam/{logisticsteam_id}/Role")
    public Result getRole(@PathVariable int logisticsteam_id, HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Map<String,Object> claims = JwtUtil.parseToken(token);
        int employeeId = (int) claims.get("id");
        String requestURI = request.getRequestURI();
        String[] resultArray = requestURI.split("/");
        int type = string2type(resultArray[2]);
        int FID = Integer.parseInt(resultArray[3]);
        System.out.println("resultArray = " + Arrays.toString(resultArray));
        // 正则表达式匹配/api/后面直到最后一个斜杠之前的所有内容，并用空字符串替换它
        int roleID = memberMapper.getMembersByEmployeeIDAndGroup(employeeId,type,FID).getCharacter();
        return roleService.getRoleWithPermissionsById(roleID);
    }

    @GetMapping("/logisticsteam/{logisticsteam_id}/personnelManagement")
    public Result personnelManagement(@PathVariable int logisticsteam_id) {
        return memberService.getMembersByGroup(3,logisticsteam_id);
    }

    @PostMapping("/logisticsteam/{logisticsteam_id}/addMember")
    public Result addMember(@PathVariable int logisticsteam_id, @RequestBody MemberGet memberGet) {

        System.out.println("memberGet = " + memberGet);
        Member member = memberGet.toMember();
        member.setForeignID(logisticsteam_id);
        member.setType(3);

        return memberService.insertMember(member);
    }

    @GetMapping("/logisticsteam/{logisticsteam_id}/getPermission")
    public Result getRole(@PathVariable int logisticsteam_id) {
        return permissionService.getPermissionByGroup(3);
    }

    @PostMapping("/logisticsteam/{logisticsteam_id}/addRole")
    public Result addRole(@PathVariable int logisticsteam_id, @RequestBody roleDto role) {

        return roleService.insertRole(role,logisticsteam_id,3);
    }

    @GetMapping("/logisticsteam/{logisticsteam_id}/getRole")
    public Result getRoleList(@PathVariable int logisticsteam_id){

        return roleService.getRoleListByGroupId(logisticsteam_id,3);
    }

    @PutMapping("/logisticsteam/{logisticsteam_id}/updateRole")
    public Result updateRole(@PathVariable int logisticsteam_id, @RequestBody roleDto2 roleDtoGet) {
        return roleService.updateRole(roleDtoGet,logisticsteam_id,3);
    }

    @PutMapping("/logisticsteam/{logisticsteam_id}/updateMember")
    public Result updateMember(@RequestBody Member member, @PathVariable int logisticsteam_id) {
        member.setType(3);
        member.setForeignID(logisticsteam_id);
        return memberService.updateMember(member);
    }

    @DeleteMapping("/logisticsteam/{logisticsteam_id}/deleteMember/{memberId}")
    public Result deleteMember(@PathVariable int memberId, @PathVariable int logisticsteam_id) {

        return memberService.deleteMember(memberId,3,logisticsteam_id);
    }

    @Autowired
    FundRequestService fundRequestService;

    @GetMapping("/logisticsteam/{logisticsteam_id}/fundApprovalStatusList")
    public Result fundApprovalStatusList(@PathVariable int logisticsteam_id) {
        return fundRequestService.selectAllFundRequestsByGroup(3,logisticsteam_id);
    }

    @PostMapping("/logisticsteam/{logisticsteam_id}/createFundApproval")
    public Result createFundApproval(@PathVariable int logisticsteam_id, @RequestBody FundRequestDto fundRequestDto, HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Map<String,Object> claims = JwtUtil.parseToken(token);
        int employeeId = (int) claims.get("id");
        FundRequest fundRequest = new FundRequest();
        fundRequest.setAmount(fundRequestDto.getAmount());
        fundRequest.setPurpose(fundRequestDto.getPurpose());
        fundRequest.setStatus(0);
        fundRequest.setFromType(3);
        fundRequest.setFromId(logisticsteam_id);
        fundRequest.setApplicant(employeeId);
        return fundRequestService.insertFundRequest(fundRequest);
    }

    @PutMapping("/logisticsteam/{logisticsteam_id}/updateFundApproval")
    public Result updateFundApproval(@PathVariable int logisticsteam_id, @RequestBody FundRequest fundRequest, HttpServletRequest request) {
        fundRequest.setFromId(logisticsteam_id);
        fundRequest.setFromType(3);
        return fundRequestService.updateFundRequest(fundRequest);
    }


}
