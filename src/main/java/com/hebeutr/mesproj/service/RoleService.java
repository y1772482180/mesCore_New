package com.hebeutr.mesproj.service;


import com.hebeutr.mesproj.dto.roleDto;
import com.hebeutr.mesproj.dto.roleDto2;
import com.hebeutr.mesproj.mapper.RoleMapper;
import com.hebeutr.mesproj.model.Permission;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    @Autowired
    RoleMapper roleMapper;

    public Result getRoleWithPermissionsById(int id) {
        try {
            Role role = roleMapper.getRoleById(id);
            if (role != null) {
                return Result.success(role.getPermissions());
            } else {
                return Result.error("Role not found with id: " + id);
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while fetching Role: " + e.getMessage());
        }
    }

    public Result insertRole(roleDto roleGet,int groupId,int type) {
        Role role = new Role();
        role.setName(roleGet.getName());
        role.setDescription(roleGet.getDescription());
        role.setGroup_id(groupId);
        role.setType(type);

        try {
            System.out.println(role);
            int result = roleMapper.insertRole(role);
            if (result > 0) {
                System.out.println(result);
                for (Integer PermissionId : roleGet.getPermissions()) {
                    roleMapper.insertRole_Per(role.getId(),PermissionId);
                }
                return Result.success(role.getId());
            } else {
                return Result.error("Failed to insert role");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while inserting role: " + e.getMessage());
        }

    }

    public Result getRoleListByGroupId(int groupId,int type) {
        try {
            List<Role> roles = roleMapper.getRoleByGroupId(groupId,type);
            if (!roles.isEmpty()) {
                return Result.success(roles);
            } else {
                return Result.error("Role not found with id: " + groupId);
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while fetching Role: " + e.getMessage());
        }
    }


    public Result updateRole(roleDto2 roleGet,int groupId,int type) {

        Role role = new Role();
        role.setName(roleGet.getName());
        role.setDescription(roleGet.getDescription());
        role.setGroup_id(groupId);
        role.setType(type);
        role.setId(roleGet.getId());

        Role roleBefore = roleMapper.getRoleById(role.getId());

        try {
            int result = roleMapper.updateRole(role);
            if (result > 0) {
                List<Permission> permissions = roleBefore.getPermissions();
                for (Permission permission : permissions) {
                    roleMapper.deleteRole_Per(roleBefore.getId(),permission.getId());
                }
                for (Integer PermissionId : roleGet.getPermissions()) {
                    roleMapper.insertRole_Per(role.getId(),PermissionId);
                }

                return Result.success("role updated successfully");
            } else {
                return Result.error("Role not found with id: " + role.getId());
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while fetching Role: " + e.getMessage());
        }


    }


}
