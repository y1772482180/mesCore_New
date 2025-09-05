package com.hebeutr.mesproj.mapper;


import com.hebeutr.mesproj.model.Permission;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PermissionMapper {
    // 插入权限
    @Insert("INSERT INTO permission(name, description) VALUES(#{name}, #{description})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertPermission(Permission permission);

    // 更新权限
    @Update("UPDATE permission SET name=#{name}, description=#{description} WHERE id=#{id}")
    void updatePermission(Permission permission);

    // 删除权限
    @Delete("DELETE FROM permission WHERE id=#{id}")
    void deletePermission(int id);

    // 根据ID获取权限
    @Select("SELECT * FROM permission WHERE id=#{id}")
    Permission getPermissionById(int id);

    // 获取所有权限
    @Select("SELECT * FROM permission where TYPEGROUP = #{type}")
    List<Permission> getAllPermissions(int type);

    // 根据角色ID获取权限
    @Select("SELECT p.* FROM permission p JOIN role_permissions rp ON p.id = rp.permission_id WHERE rp.role_id=#{role_id}")
    List<Permission> getPermissionsByRoleId(int role_id);




}
