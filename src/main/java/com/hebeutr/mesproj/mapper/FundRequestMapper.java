package com.hebeutr.mesproj.mapper;


import com.hebeutr.mesproj.model.FundRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface FundRequestMapper {

    @Insert("INSERT INTO fundRequests (status, applicant, fromType, fromId, amount, creationDate, approvalDate,PURPOSE) " +
            "VALUES (#{status}, #{applicant}, #{fromType}, #{fromId}, #{amount}, NOW(), #{approvalDate},#{purpose})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertFundRequest(FundRequest fundRequest);

    @Update("UPDATE fundRequests SET status=#{status}, applicant=#{applicant}, fromType=#{fromType}, " +
            "fromId=#{fromId}, amount=#{amount}, approvalDate=#{approvalDate} ,purpose= #{purpose} WHERE id=#{id}")
    void updateFundRequest(FundRequest fundRequest);

    @Delete("DELETE FROM fundRequests WHERE id=#{id}")
    void deleteFundRequest(int id);

    @Select("SELECT * FROM fundRequests WHERE id=#{id}")
    FundRequest selectFundRequestById(int id);

    @Select("SELECT * FROM fundRequests")
    List<FundRequest> selectAllFundRequests();

    @Select("SELECT * FROM fundRequests where FROMTYPE = #{type} and FROMID = #{groupId}")
    List<FundRequest> selectAllFundRequestsByGroup(int type ,int groupId);

}
