package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.PermissionUrl;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PermissionUrlMapper {
    // 插入权限URL
    @Insert("INSERT INTO PERMISSIONURL(permission_id, url) VALUES(#{permission_id}, #{url})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertPermissionUrl(PermissionUrl permissionUrl);

    // 更新权限URL
    @Update("UPDATE PERMISSIONURL SET permission_id=#{permission_id}, url=#{url} WHERE id=#{id}")
    void updatePermissionUrl(PermissionUrl permissionUrl);

    // 删除权限URL
    @Delete("DELETE FROM PERMISSIONURL WHERE id=#{id}")
    void deletePermissionUrl(int id);

    // 根据ID获取权限URL
    @Select("SELECT * FROM PERMISSIONURL WHERE id=#{id}")
    PermissionUrl getPermissionUrlById(int id);


    // 根据ID获取权限URL
    @Select("SELECT * FROM PERMISSIONURL WHERE permission_id=#{permission_id}")
    List<PermissionUrl> getPermissionUrlByPermissionId(int permission_id);


    // 获取所有权限URL
    @Select("SELECT * FROM PERMISSIONURL")
    List<PermissionUrl> getAllPermissionUrls();

}

/*
package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.Permission_Url;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PermissionUrlMapper {

    // 插入权限URL
    @Insert("INSERT INTO permission_url(permission_id, url) VALUES(#{permission_id}, #{url})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertPermissionUrl(Permission_Url permissionUrl);

    // 更新权限URL
    @Update("UPDATE permission_url SET permission_id=#{permission_id}, url=#{url} WHERE id=#{id}")
    void updatePermissionUrl(Permission_Url permissionUrl);

    // 删除权限URL
    @Delete("DELETE FROM permission_url WHERE id=#{id}")
    void deletePermissionUrl(int id);

    // 根据ID获取权限URL
    @Select("SELECT * FROM permission_url WHERE id=#{id}")
    Permission_Url getPermissionUrlById(int id);

    // 获取所有权限URL
    @Select("SELECT * FROM permission_url")
    List<Permission_Url> getAllPermissionUrls();
}
 */
