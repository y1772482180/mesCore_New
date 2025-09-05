package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.PermissionMapper;
import com.hebeutr.mesproj.model.Permission;
import com.hebeutr.mesproj.model.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermissionService {
    @Autowired
    PermissionMapper permissionMapper;

    public Result getPermissionByGroup(int type) {
            try {
                List<Permission> permissions= permissionMapper.getAllPermissions(type);

                if (!permissions.isEmpty()) {
                    return Result.success(permissions);
                } else {
                    return Result.error("permissions not found with type: " + type);
                }
            } catch (Exception e) {
                // Log the exception details here for debugging purposes
                return Result.error("An error occurred while fetching permissions: " + e.getMessage());
            }

    }
}
