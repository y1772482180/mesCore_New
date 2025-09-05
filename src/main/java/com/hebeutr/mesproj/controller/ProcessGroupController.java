package com.hebeutr.mesproj.controller;

import com.hebeutr.mesproj.dto.FundRequestDto;
import com.hebeutr.mesproj.dto.MemberGet;
import com.hebeutr.mesproj.dto.roleDto;
import com.hebeutr.mesproj.dto.roleDto2;
import com.hebeutr.mesproj.mapper.MemberMapper;
import com.hebeutr.mesproj.mapper.ProjectGroupMapper;
import com.hebeutr.mesproj.mapper.RoleMapper;
import com.hebeutr.mesproj.model.*;
import com.hebeutr.mesproj.service.*;
import com.hebeutr.mesproj.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/api/processGroup")
public class ProcessGroupController {

    @Autowired
    private MemberService memberService;

    public int string2type(String str) {
        switch (str) {
            case "processGroup":
                return 2;

        }
        return 0;
    }

    @Autowired
    RoleMapper roleMapper;

    @Autowired
    RoleService roleService;

    @Autowired
    MemberMapper memberMapper;

    @Autowired
    PermissionService permissionService;

    @Autowired
    TaskService taskService;

    @Autowired
    ProcessGroupService processGroupService;

    @Autowired
    FundRequestService fundRequestService;

    @Autowired
    TransportService transportService;
    @Autowired
    OAIService oaiService;

    @Autowired
    TaskDataInProcessService taskDataInProcessService;

    @Autowired
    TaskQualitySummaryService taskQualitySummaryService;


    @GetMapping("/{processGroupId}/Role")
    public Result getRole(@PathVariable int processGroupId, HttpServletRequest request) {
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


    @GetMapping("/{processGroupId}/personnelManagement")
    public Result personnelManagement(@PathVariable int processGroupId) {
        return memberService.getMembersByGroup(2,processGroupId);
    }

    @PostMapping("/{processGroupId}/addMember")
    public Result addMember(@PathVariable int processGroupId, @RequestBody MemberGet memberGet) {

        System.out.println("memberGet = " + memberGet);
        Member member = memberGet.toMember();
        member.setForeignID(processGroupId);
        member.setType(2);

        return memberService.insertMember(member);
    }

    @GetMapping("/{processGroupId}/getPermission")
    public Result getRole(@PathVariable int processGroupId) {
        return permissionService.getPermissionByGroup(2);
    }

    @PostMapping("/{processGroupId}/addRole")
    public Result addRole(@PathVariable int processGroupId, @RequestBody roleDto role) {

        return roleService.insertRole(role,processGroupId,2);
    }

    @GetMapping("/{processGroupId}/taskDecomposition")
    public Result taskDecomposition(@PathVariable int processGroupId) {

        return processGroupService.getTasksByProcessGroup(processGroupId);
    }

    @PutMapping("/{processGroupId}/UpdateTask")
    public Result updateTask(@PathVariable int processGroupId, @RequestBody Task task) {
        return taskService.updateTask(task);
    }

    @PostMapping("/{processGroupId}/subordinateGroupCreate")
    public Result subordinateGroupCreate(@PathVariable int processGroupId, @RequestBody ProcessGroup processGroup, HttpServletRequest request) {
        processGroup.setUp_process_group_id(processGroupId);
        String token = request.getHeader("Authorization");
        Map<String,Object> claims = JwtUtil.parseToken(token);
        int employeeId = (int) claims.get("id");
        return processGroupService.insertProcessGroup(processGroup,employeeId);
    }

    @GetMapping("/{processGroupId}/getSubordinateGroup")
    public Result getSubordinateGroup(@PathVariable int processGroupId) {

        return processGroupService.getDownProcessGroupByGroupId(processGroupId);
    }

    @GetMapping("/{processGroupId}/getRole")
    public Result getRoleList(@PathVariable int processGroupId){

        return roleService.getRoleListByGroupId(processGroupId,2);
    }

    @PutMapping("/{processGroupId}/updateRole")
    public Result updateRole(@PathVariable int processGroupId, @RequestBody roleDto2 roleDtoGet) {
        return roleService.updateRole(roleDtoGet,processGroupId,2);
    }

    @PutMapping("/{processGroupId}/updateMember")
    public Result updateMember(@RequestBody Member member, @PathVariable int processGroupId) {
        member.setType(2);
        member.setForeignID(processGroupId);
        return memberService.updateMember(member);
    }
    /**
     * 删除指定 MemberID 的 Member 记录
     */
    @DeleteMapping("/{processGroupId}/deleteMember/{memberId}")
    public Result deleteMember(@PathVariable int memberId, @PathVariable int processGroupId) {

        return memberService.deleteMember(memberId,2,processGroupId);
    }


    @GetMapping("/{processGroupId}/fundApprovalStatusList")
    public Result fundApprovalStatusList(@PathVariable int processGroupId) {
        return fundRequestService.selectAllFundRequestsByGroup(2,processGroupId);
    }

    @PostMapping("/{processGroupId}/createFundApproval")
    public Result createFundApproval(@PathVariable int processGroupId, @RequestBody FundRequestDto fundRequestDto, HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Map<String,Object> claims = JwtUtil.parseToken(token);
        int employeeId = (int) claims.get("id");
        FundRequest fundRequest = new FundRequest();
        fundRequest.setAmount(fundRequestDto.getAmount());
        fundRequest.setPurpose(fundRequestDto.getPurpose());
        fundRequest.setStatus(0);
        fundRequest.setFromType(2);
        fundRequest.setFromId(processGroupId);
        fundRequest.setApplicant(employeeId);
        return fundRequestService.insertFundRequest(fundRequest);
    }

    @PutMapping("/{processGroupId}/updateFundApproval")
    public Result updateFundApproval(@PathVariable int processGroupId, @RequestBody FundRequest fundRequest, HttpServletRequest request) {
        fundRequest.setFromId(processGroupId);
        fundRequest.setFromType(2);
        return fundRequestService.updateFundRequest(fundRequest);
    }

    @GetMapping("/{processGroupId}/getTransportRequest")
    public Result getTransportRequest(@PathVariable int processGroupId) {
        return transportService.getTransportsByGroup(2,processGroupId);
    }
    @PostMapping("/{processGroupId}/createTransportRequest")
    public Result createTransportRequest(@PathVariable int processGroupId, @RequestBody Transport transport) {
        transport.setStatus(1);
        return transportService.createTransport(transport);
    }
     //物流:物流请求，请求查看
    @GetMapping("/{processGroupId}/getOAI")
    public Result getOAI(@PathVariable int processGroupId) {
        return oaiService.getOAIByGroup(processGroupId,2);
    }
    @PutMapping("/{processGroupId}/updateOAI")
    public Result updateOAI(@PathVariable int processGroupId, @RequestBody OAI oai) {
        return oaiService.updateOAI(oai);
    }
     //接收发出:查看，更改确认


    //任务数据
    @GetMapping("/{processGroupId}/getTaskData/{taskId}")
    public Result getTaskDataByTaskId(@PathVariable int taskId) {
        return taskDataInProcessService.getTaskDataInProcessByTaskId(taskId);
    }
    @GetMapping("/{processGroupId}/getAllTaskData")
    public Result getAllTaskDataInProcess() {
        return taskDataInProcessService.getAllTaskDataInProcess();
    }
    @PostMapping("/{processGroupId}/insertTaskData")
    public Result insertTaskData(@PathVariable int processGroupId, @RequestBody TaskDataInProcess taskDataInProcess) {
        return taskDataInProcessService.insertTaskDataInProcess(taskDataInProcess);
    }
    @PostMapping
    public Result generateSummary(@PathVariable int processGroupId, @PathVariable int taskId) {
        return taskQualitySummaryService.generateSummary(taskId);
    }
    @GetMapping("/{processGroupId}/getAllSummary")
    public Result getAllSummary() {
        return taskQualitySummaryService.getAllTaskQualitySummary();
    }
    @GetMapping("/{processGroupId}/getSummaryByTaskId/{taskId}")
    public Result getSummaryByTaskId(@PathVariable int taskId) {
        return taskQualitySummaryService.getTaskQualitySummaryByTaskId(taskId);
    }
}
