package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.dto.memberByEid;
import com.hebeutr.mesproj.dto.memberDto2;
import com.hebeutr.mesproj.mapper.EmployeeMapper;
import com.hebeutr.mesproj.mapper.MemberMapper;
import com.hebeutr.mesproj.mapper.ProjectGroupMapper;
import com.hebeutr.mesproj.mapper.RoleMapper;
import com.hebeutr.mesproj.model.Member;
import com.hebeutr.mesproj.model.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MemberService {

    @Autowired
    MemberMapper memberMapper;
    @Autowired
    RoleMapper roleMapper;

    @Autowired
    ProjectGroupMapper projectGroupMapper;
    @Autowired
    EmployeeMapper employeeMapper;
    public Result getMembersByEmployeeID(int employeeId) {
        // 调用 MemberMapper 中的方法，根据 EmployeeID 获取 Member 列表
        List<Member> members = memberMapper.getMembersByEmployeeID(employeeId);
        List<memberByEid> memberByEids = new ArrayList<memberByEid>();
        for (Member member : members) {
            String name ="";
            switch (member.getType()){
                case 1:
                    name += projectGroupMapper.getProjectGroupById(member.getForeignID()).getProject_group_name();
                    break;
            }
            memberByEid memberByEid = new memberByEid();
            memberByEid.setALL(member);
            memberByEid.setName(name);
            memberByEids.add(memberByEid);
        }
        if (members != null && !members.isEmpty()) {
            // 如果找到 Members，则返回成功的响应结果
            return Result.success(memberByEids);
        } else {
            // 如果没有找到任何 Members，则返回错误信息
            return Result.error("No members found for the given EmployeeID");
        }
    }


    public Result getMembersByGroup(int type,int foreignID) {
        List<Member> members = memberMapper.getMembersByTypeAndFid(type,foreignID);
        try {
            if (!members.isEmpty()) {
                List<memberDto2> memberDto2s = new ArrayList<memberDto2>();
                for (Member member : members) {
                    String name = employeeMapper.getEmployeeById(member.getEmployeeID()).getName();
                    String role = roleMapper.getRoleById(member.getCharacter()).getName();
                    memberDto2 memberDto2d = new memberDto2();
                    memberDto2d.setMEMBER_ID(member.getMember_id());
                    memberDto2d.setDesc(member.getDesc());
                    memberDto2d.setName(name);
                    memberDto2d.setRoleName(role);
                    memberDto2d.setEmployeeID(member.getEmployeeID());
                    memberDto2s.add(memberDto2d);
                }

                return Result.success(memberDto2s);
            } else {
                return Result.error("Failed to get Members");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while inserting Member: " + e.getMessage());
        }
    }

    /**
     * 插入新的 Member 记录
     */
    public Result insertMember(Member member) {
        if(memberMapper.getMembersByEmployeeIDAndGroup(member.getEmployeeID(),member.getType(),member.getForeignID())!=null)
            return Result.error("Member Already Exists");

        try {

            System.out.println(member);

            int result = memberMapper.insertMember(member);
            if (result > 0) {
                return Result.success("Member inserted successfully");
            } else {
                return Result.error("Failed to insert Member");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while inserting Member: " + e.getMessage());
        }
    }

    /**
     * 更新现有 Member 记录
     */
    public Result updateMember(Member member) {

        try {
            int result = memberMapper.updateMember(member);
            if (result > 0) {
                return Result.success("Member updated successfully");
            } else {
                return Result.error("Failed to update Member");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while updating Member: " + e.getMessage());
        }
    }

    /**
     * 删除指定 MemberID 的 Member 记录
     */
    public Result deleteMember(int memberId,int type ,int groupId) {
        if(memberMapper.getMembersByMemberIDAndGroup(memberId,type,groupId)==null){
            return Result.error("该用户不在本项目组");
        }
        try {
            int result = memberMapper.deleteMember(memberId);
            if (result > 0) {
                return Result.success("Member deleted successfully");
            } else {
                return Result.error("Failed to delete Member");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while deleting Member: " + e.getMessage());
        }
    }
}
