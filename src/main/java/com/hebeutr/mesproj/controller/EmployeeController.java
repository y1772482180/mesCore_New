package com.hebeutr.mesproj.controller;


import com.hebeutr.mesproj.model.Employee;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // 创建员工
    @PostMapping
    public Result createEmployee(@RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }

    // 获取单个员工信息
    @GetMapping("/{employeeId}")
    public Result getEmployeeById(@PathVariable int employeeId) {
        return employeeService.getEmployeeById(employeeId);
    }

    // 更新员工信息
    @PutMapping
    public Result updateEmployee(@RequestBody Employee employee) {
        return employeeService.updateEmployee(employee);
    }

    // 删除员工
    @DeleteMapping("/{employeeId}")
    public Result deleteEmployee(@PathVariable int employeeId) {
        return employeeService.deleteEmployee(employeeId);
    }
}