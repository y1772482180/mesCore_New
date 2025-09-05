package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.EmployeeMapper;
import com.hebeutr.mesproj.model.Employee;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeService {

    @Autowired
    EmployeeMapper employeeMapper;

    public Result login(String username, String password) {
        Employee employee = employeeMapper.getEmployeeByName(username);

        if(employee==null){
            //未注册
            return Result.error("未注册");
        }else if(employee.getPassword().equals(password)){
            Map<String,Object> claims = new HashMap<>();
            claims.put("id",employee.getEmployee_id());
            String token =  JwtUtil.genToken(claims);
            //登录成功
            return Result.success(token);
        }
        //登录失败
        return Result.error("密码错误或其他异常");
    }

    public Result createEmployee(Employee employee) {
        if(employeeMapper.getEmployeeByName(employee.getName()) != null){
            return Result.error("用户名重复");
        }
        if(employeeMapper.insertEmployee(employee) >0){
            return Result.success("Employee created");
        }
        return Result.error("Employee not created");
    }


    public Result deleteEmployee(int employeeId) {
            // 再删除 Employee 表中的记录
            if (employeeMapper.deleteEmployee(employeeId) == 1) {
                return Result.success("Employee deleted");
            } else {
                return Result.error("Failed to delete employee from Employee table");
            }

    }

    public Result updateEmployee(Employee employee) {
        // 更新 Employee 表中的记录
        if(employeeMapper.getEmployeeByName(employee.getName()) != null){
            return Result.error("用户名重复");
        }
        if (employeeMapper.updateEmployee(employee) == 1) {
            // 更新 UserAP 表中的记录
                    return Result.success("Employee updated");
        } else {
            return Result.error("Failed to update employee in Employee table");
        }
    }

    public Result getEmployeeById(int employeeId) {
        Employee employee = employeeMapper.getEmployeeById(employeeId);
        if (employee != null) {
            return Result.success(employee);
        } else {
            return Result.error("Employee not found");
        }
    }

    public Result getAllEmployees() {
        List<Employee> employees = employeeMapper.getAllEmployee();
        List<Employee> employeesOut = new ArrayList<>();
        for (Employee employee : employees) {
            employee.setBase_salary(0);
            employee.setPassword(null);
            employee.setBank_account_number(null);
            employeesOut.add(employee);
        }
        return Result.success(employeesOut);
    }

}
