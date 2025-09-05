package com.hebeutr.mesproj.controller;

import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.dto.UserAP;
import com.hebeutr.mesproj.service.UserAPService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserAPController {

    @Autowired
    UserAPService userAPService;

    @PostMapping("api/user/login")
    public Result login(@RequestBody UserAP loginUser) {
        System.out.println(loginUser);
       return userAPService.login(loginUser.getId(),loginUser.getPassword());
    }

    //实际上使用不到的，仅仅演示
    @PostMapping("api/user/register")
    public Result register(@RequestBody UserAP regUser) {
        System.out.println(regUser);
        return userAPService.register(regUser);
    }

    @PostMapping("api/user/setPassword")
    public Result setPassword(@RequestBody UserAP setUser) {
        System.out.println(setUser);
        return userAPService.setPassword(setUser);
    }

}
