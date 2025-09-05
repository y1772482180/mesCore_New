package com.hebeutr.mesproj.controller;


import com.hebeutr.mesproj.model.Member;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.service.MemberService;
import com.hebeutr.mesproj.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    @Autowired
    private MemberService memberService;

    /**
     * 根据 EmployeeID 查询所有关联的 Member 信息
     */
    @GetMapping("/byEmployee")
    public Result getMembersByEmployeeID(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        Map<String,Object>claims = JwtUtil.parseToken(token);
        int employeeId = (int) claims.get("id");
        return memberService.getMembersByEmployeeID(employeeId);
    }

    /**
     * 插入新的 Member 记录
     */
    @PostMapping("/")
    public Result insertMember(@RequestBody Member member) {
        return memberService.insertMember(member);
    }

    /**
     * 更新现有 Member 记录
     */
    @PutMapping("/")
    public Result updateMember(@RequestBody Member member) {
        return memberService.updateMember(member);
    }

  //  /**
  //   * 删除指定 MemberID 的 Member 记录
  //   */
  //  @DeleteMapping("/{memberId}")
  //  public Result deleteMember(@PathVariable int memberId) {
   //     return memberService.deleteMember(memberId);
  //  }


}
