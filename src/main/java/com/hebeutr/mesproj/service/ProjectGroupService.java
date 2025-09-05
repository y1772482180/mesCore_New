package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.dto.roleDto;
import com.hebeutr.mesproj.mapper.*;
import com.hebeutr.mesproj.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProjectGroupService {

    @Autowired
    ProjectMapper projectMapper;

    @Autowired
    ProjectGroupMapper projectGroupMapper;

    @Autowired
    ProjectService projectService;
    @Autowired
    TaskMapper taskMapper;
    @Autowired
    private PermissionMapper permissionMapper;
    @Autowired
    RoleMapper roleMapper;
    @Autowired
    private RoleService roleService;

    public Result getProjectByGroupId(int groupId) {
        try {
            ProjectGroup projectGroup = projectGroupMapper.getProjectGroupById(groupId);
            if (projectGroup != null) {
                try {
                    Project project = projectMapper.getProjectById(projectGroup.getProject_id());
                    if (project != null) {

                        return Result.success(project);
                    } else {
                        return Result.error("项目获取失败 ");
                    }
                } catch (Exception e) {
                    // Log the exception details here for debugging purposes
                    return Result.error("An error occurred while fetching project: " + e.getMessage());
                }

            } else {
                return Result.error("项目组获取失败 ");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while fetching project: " + e.getMessage());
        }

    }

    public Result getTaskByGroupId(int groupId) {
        Result result= getProjectByGroupId(groupId);
        try {
            ProjectGroup projectGroup = (ProjectGroup) result.getData();
            int projectId = projectGroup.getProject_id();
//            List<Task> tasks = taskMapper.get
        }catch (Exception e) {
            return Result.error("An error occurred while fetching project: " + e.getMessage());
        }

            return null;
    }

    @Autowired
    MemberMapper memberMapper;
    public Result insertProjectGroup(ProjectGroup projectGroup,int Eid) {
        try {
            // 插入任务到数据库中
            int result = projectGroupMapper.insertProjectGroup(projectGroup);
            if (result > 0) {
                //创建初始角色
                roleDto role = new roleDto();
//                role.setGroup_id(projectGroup.getProject_id());
                role.setName("Admin");

                role.setDescription("初始管理员");
                List<Integer> permissions = new ArrayList<>();
                List<Permission> permissions1 =  permissionMapper.getAllPermissions(1);
                for (Permission permission : permissions1) {
                    permissions.add(permission.getId());
                }
                role.setPermissions(permissions);
                try{
                    int roleID = (int)roleService.insertRole(role,projectGroup.getProject_group_id(),1).getData();
                    // 创建初始member
                    Member member = new Member();
                    member.setForeignID(projectGroup.getProject_id());
                    member.setType(1);
                    member.setCharacter(roleID);
                    member.setEmployeeID(Eid);

                    int result2 = memberMapper.insertMember(member);
                    if (result2 > 0) {return Result.success("Task created successfully");}
                    else  return Result.error("An error occurred while creating the role");
                }catch (Exception e) {
                    return Result.error("An error occurred while creating the role: " + e.getMessage());
                }
            }
            return Result.error("An error occurred while creating the task: " + projectGroup);
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            e.printStackTrace();
            return Result.error("An error occurred while creating the task: " + e.getMessage());
        }

    }

    public Result getDownProjectGroupByGroupId(int groupId) {
        try {
            List<ProjectGroup> projectGroups = projectGroupMapper.getDownProjectGroupById(groupId);
            if (!projectGroups.isEmpty()) {
                return Result.success(projectGroups);
            } else {
                return Result.error("项目组获取失败 ");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while fetching project: " + e.getMessage());
        }
    }
}
