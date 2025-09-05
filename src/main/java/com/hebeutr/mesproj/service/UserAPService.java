package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.UserAPMapper;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.dto.UserAP;
import com.hebeutr.mesproj.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserAPService {
    @Autowired
    UserAPMapper userAPMapper;

    public Result login(int username, String password) {
        UserAP userAP= userAPMapper.getUserByID(username);
        if(userAP==null){
            //未注册
            return Result.error("未注册");
        }else if(userAP.getPassword().equals(password)){
            Map<String,Object> claims = new HashMap<>();
            claims.put("id",userAP.getId());
            String token =  JwtUtil.genToken(claims);
            //登录成功
            return Result.success(token);
        }
        //登录失败
        return Result.error("密码错误或其他异常");
    }

    public Result register(UserAP userAP) {
        if(userAPMapper.insertUserAP(userAP)==1){
            // 通过
            return Result.success();
        }
        // 失败
        return Result.error("错误");
    }

    public Result setPassword(UserAP userAP) {
        UserAP userAPys=userAPMapper.getUserByID(userAP.getId());

        if(userAPys==null){
            // 没有该用户
            return Result.error("没有该用户");
        }
        if(userAP.getPassword().equals(userAPys.getPassword())){
            // 密码相同
            return Result.error("密码相同");
        }
        if(userAPMapper.updateUserAP(userAP)==1){
            //成功
            return Result.success();
        }
        // 其他异常
        return Result.error("其他异常");

    }

}
