package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.dto.roleDto;
import com.hebeutr.mesproj.mapper.MemberMapper;
import com.hebeutr.mesproj.mapper.PermissionMapper;
import com.hebeutr.mesproj.mapper.ProcessGroupMapper;
import com.hebeutr.mesproj.mapper.TaskMapper;
import com.hebeutr.mesproj.model.*;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProcessGroupService {
    @Autowired
    ProcessGroupMapper processGroupMapper;
    @Autowired
    TaskMapper taskMapper;
    @Autowired
    PermissionMapper permissionMapper;
    @Autowired
    RoleService roleService;
    @Autowired
    MemberMapper memberMapper;

    public Result getTasksByProcessGroup(int processGroup) {
        try {
            List<Task> tasks = taskMapper.getTasksByProcessGroupId(processGroup);
            if (tasks != null && !tasks.isEmpty()) {
                return Result.success(tasks);
            } else {
                return Result.error("No tasks found for process group: " + processGroup);
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            // You may use a logging framework like SLF4J or Java Util Logging
            // For now, we will print the stack trace to stderr
            e.printStackTrace();
            return Result.error("An error occurred while fetching tasks for process group: " + e.getMessage());
        }
    }

    public Result insertProcessGroup(ProcessGroup processGroup, int Eid) {
        try {
            // 插入任务到数据库中
            int result = processGroupMapper.insertProcessGroup(processGroup);
            if (result > 0) {
                //创建初始角色
                roleDto role = new roleDto();
//                role.setGroup_id(projectGroup.getProject_id());
                role.setName("Admin");

                role.setDescription("初始管理员");
                List<Integer> permissions = new ArrayList<>();
                List<Permission> permissions1 =  permissionMapper.getAllPermissions(2);
                for (Permission permission : permissions1) {
                    permissions.add(permission.getId());
                }
                role.setPermissions(permissions);
                try{
                    int roleID = (int)roleService.insertRole(role,processGroup.getProcess_group_id(),2).getData();
                    // 创建初始member
                    Member member = new Member();
                    //member.setForeignID(processGroup.getProject_id());
                    member.setType(2);
                    member.setCharacter(roleID);
                    member.setEmployeeID(Eid);

                    int result2 = memberMapper.insertMember(member);
                    if (result2 > 0) {return Result.success("Task created successfully");}
                    else  return Result.error("An error occurred while creating the role");
                }catch (Exception e) {
                    return Result.error("An error occurred while creating the role: " + e.getMessage());
                }
            }
            return Result.error("An error occurred while creating the task: " + processGroup);
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            e.printStackTrace();
            return Result.error("An error occurred while creating the task: " + e.getMessage());
        }

    }

    public Result getDownProcessGroupByGroupId(int groupId) {
        try {
            List<ProcessGroup> processGroups = processGroupMapper.getDownProcessGroupById(groupId);
            if (! processGroups.isEmpty()) {
                return Result.success( processGroups);
            } else {
                return Result.error("工艺组获取失败 ");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while fetching  process: " + e.getMessage());
        }
    }
}
