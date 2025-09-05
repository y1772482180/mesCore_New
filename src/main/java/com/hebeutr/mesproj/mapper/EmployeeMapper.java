package com.hebeutr.mesproj.mapper;


import com.hebeutr.mesproj.model.Employee;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface EmployeeMapper {

    @Select("select * from EMPLOYEE where #{id} = EMPLOYEE_ID")
    public Employee getEmployeeById(int id);

    @Select("select * from EMPLOYEE ")
    public List<Employee> getAllEmployee();

    @Select("select * from EMPLOYEE where #{name} = NAME")
    public Employee getEmployeeByName(String name);


    @Insert("insert into EMPLOYEE (NAME,SKILL_LEVEL,WORK_STATUS,WORK_HOURS,PERFORMANCE_SCORE,BASE_SALARY,BANK_ACCOUNT_NUMBER,SUPERVISOR_ID,PASSWORD) " +
            "values (#{name},#{skill_level},#{work_status},#{work_hours},#{performance_score},#{supervisor_id},#{base_salary},#{bank_account_number},#{password})")
    @Options(useGeneratedKeys = true, keyProperty = "employee_id")
    public int insertEmployee(Employee employee);

    @Update("UPDATE EMPLOYEE " +
            "SET name = #{name}, " +
            "    skill_level = #{skill_level}, " +
            "    work_status = #{work_status}, " +
            "    work_hours = #{work_hours}, " +
            "    performance_score = #{performance_score}, " +
            "    base_salary = #{base_salary}, " +
            "    bank_account_number = #{bank_account_number}, " +
            "    supervisor_id = #{supervisor_id}, " +
            "    password = #{password} " +
            "WHERE employee_id = #{employee_id}")
    public int updateEmployee(Employee employee);


    @Delete("DELETE FROM EMPLOYEE WHERE employee_id = #{employee_id}")
    public int  deleteEmployee(int employee_id);


}
