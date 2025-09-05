package com.hebeutr.mesproj.mapper;


import com.hebeutr.mesproj.model.Role;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface RoleMapper {

    // 插入角色
    @Insert("INSERT INTO roles(name, description, group_id, type) VALUES(#{name}, #{description}, #{group_id}, #{type})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertRole(Role role);

    // 更新角色
    @Update("UPDATE roles SET name=#{name}, description=#{description}, group_id=#{group_id}, type=#{type} WHERE id=#{id}")
    int updateRole(Role role);

    // 删除角色
    @Delete("DELETE FROM roles WHERE id=#{id}")
    void deleteRole(int id);

    // 根据ID获取角色
    @Select("SELECT * FROM roles WHERE id=#{id}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "name", column = "name"),
            @Result(property = "description", column = "description"),
            @Result(property = "group_id", column = "group_id"),
            @Result(property = "type", column = "type"),
            @Result(property = "permissions", column = "id", javaType = List.class,
                    many = @Many(select = "com.hebeutr.mesproj.mapper.PermissionMapper.getPermissionsByRoleId"))
    })
    Role getRoleById(int id);

    // 根据ID获取角色
    @Select("SELECT * FROM roles WHERE group_id=#{id} and type =#{type}")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "name", column = "name"),
            @Result(property = "description", column = "description"),
            @Result(property = "group_id", column = "group_id"),
            @Result(property = "type", column = "type"),
            @Result(property = "permissions", column = "id", javaType = List.class,
                    many = @Many(select = "com.hebeutr.mesproj.mapper.PermissionMapper.getPermissionsByRoleId"))
    })
    List<Role> getRoleByGroupId(int id,int type);
    // 获取所有角色
    @Select("SELECT * FROM roles")
    @Results({
            @Result(property = "id", column = "id"),
            @Result(property = "name", column = "name"),
            @Result(property = "description", column = "description"),
            @Result(property = "group_id", column = "group_id"),
            @Result(property = "type", column = "type"),
            @Result(property = "permissions", column = "id", javaType = List.class,
                    many = @Many(select = "com.hebeutr.mesproj.mapper.PermissionMapper.getPermissionsByRoleId"))
    })
    List<Role> getAllRoles();

    @Insert("INSERT INTO ROLE_PERMISSIONS(role_id, permission_id) VALUES(#{role_id}, #{permission_id})")
    int insertRole_Per(int role_id, int permission_id);

    @Delete("DELETE FROM ROLE_PERMISSIONS WHERE role_id=#{role_id} and permission_id =#{permission_id}")
    int deleteRole_Per(int role_id, int permission_id);

}