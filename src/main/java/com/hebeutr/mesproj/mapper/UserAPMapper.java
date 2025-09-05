package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.dto.UserAP;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserAPMapper {

    @Select("select * from USERAP where ID = #{id}")
    public UserAP getUserByID(int id);

    @Insert("insert into USERAP values (#{id},#{password})")
    public int insertUserAP(UserAP userAP);

    @Update("update USERAP set PASSWORD = #{password} where id = #{id}")
    public int updateUserAP(UserAP userAP);

    @Delete("DELETE FROM USER_AP WHERE id = #{id}")
    public int deleteUserAP(int id);


}
