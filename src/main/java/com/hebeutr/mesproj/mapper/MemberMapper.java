package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.Member;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MemberMapper {
    /**
     * 根据 EmployeeID 查询所有关联的 Member 信息
     */

    @Select("SELECT * FROM MEMBER WHERE EmployeeID = #{employeeId} and TYPE = #{type} and FOREIGNID = #{groupId}")
    Member getMembersByEmployeeIDAndGroup(int employeeId,int type ,int groupId);

    @Select("SELECT * FROM MEMBER WHERE MEMBER_ID = #{member} and TYPE = #{type} and FOREIGNID = #{groupId}")
    Member getMembersByMemberIDAndGroup(int member,int type ,int groupId);


    @Select("SELECT * FROM MEMBER WHERE EmployeeID = #{employeeId}")
    List<Member> getMembersByEmployeeID(int employeeId);


    @Select("SELECT * FROM MEMBER WHERE FOREIGNID=#{fid} and TYPE = #{type}")
    List<Member> getMembersByTypeAndFid(int type,int fid);

/*
private int MEMBER_ID;
    private int type;
    private int ForeignID;
    private int EmployeeID;
    private String desc;
    private int character;
 */

    /**
     * 插入新的 Member 记录
     */
    @Insert("INSERT INTO MEMBER (type, ForeignID, EmployeeID, `desc`, `CHARACTER`) VALUES (#{type}, #{ForeignID}, #{EmployeeID}, #{desc}, #{character})")
    @Options(useGeneratedKeys = true, keyProperty = "memberId")
    int insertMember(Member member);

    /**
     * 更新现有 Member 记录
     */
    @Update("UPDATE MEMBER SET `desc` = #{desc}, `CHARACTER` = #{character} WHERE member_id = #{member_id}")
    int updateMember(Member member);

    /**
     * 删除指定 MemberID 的 Member 记录
     */
    @Delete("DELETE FROM MEMBER WHERE member_id = #{memberId}")
    int deleteMember(int memberId);
}
