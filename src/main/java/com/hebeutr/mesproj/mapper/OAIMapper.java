package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.OAI;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OAIMapper {

    @Select("SELECT * FROM oai WHERE oai_id = #{oai_id}")
    public OAI getOAIById(int oai_id);

    @Select("SELECT * FROM oai")
    public List<OAI> getAllOAI();

    @Select("SELECT * FROM oai WHERE oai_locationid = #{location_id} And oai_lotype=#{oai_lotype}")
    public List<OAI> getOAIByGroup(int location_id,int oai_lotype);//根据库位id查询



    @Select("select * from oai where oai_transportid in (select id from transport where manager_id=#{managerId})")
    public List<OAI> getOAIByManagerId(int managerId);

    @Insert("INSERT INTO oai (oai_id, oai_type, oai_locationid,oai_lotype, oai_itemid ,oai_itemnum, oai_itemunit, oai_status,oai_transportid) " +
            "VALUES (#{oai_id}, #{oai_type}, #{oai_locationid}, #{oai_lotype},#{oai_itemid}, #{oai_itemnum}, #{oai_itemunit}, #{oai_status},#{oai_transportid})")
    public int insertOAI(OAI oai);
    @Update("UPDATE oai SET oai_type=#{oai_type}, oai_locationid=#{oai_locationid},oai_lotype= #{oai_lotype}, oai_itemid=#{oai_itemid}, oai_itemnum=#{oai_itemnum}, oai_itemunit=#{oai_itemunit}, oai_status=#{oai_status} WHERE oai_id=#{oai_id}")
    public int updateOAI(OAI oai);

    @Delete("DELETE FROM oai WHERE oai_id=#{oai_id}")
    public int deleteOAI(int oai_id);
}
