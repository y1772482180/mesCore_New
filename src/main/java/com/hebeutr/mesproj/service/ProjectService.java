package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.ProjectMapper;
import com.hebeutr.mesproj.model.Project;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService {


    @Autowired
    ProjectMapper projectMapper;

    public Result getAllProjects() {

        try {
            List<Project> projects = projectMapper.getAllProjects();
            if (!projects.isEmpty()) {
                return Result.success(projects);
            } else {
                return Result.error("project not found ");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while fetching project: " + e.getMessage());
        }
    }
    public Result updateProject(Project project) {
        try {
            // 调用Mapper中的updateProject方法更新现有项目的信息
            int result = projectMapper.updateProject(project);

            if (result > 0) {
                // 如果更新成功，返回成功的Result对象，并可选择性地包含更新后的项目信息
                return Result.success("Project updated successfully");
            } else {
                // 如果更新失败（例如没有找到要更新的项目），返回错误的Result对象
                return Result.error("Failed to update project, it may not exist");
            }
        } catch (Exception e) {
            // 记录异常详情以供调试
            // 可能还需要记录日志或进行其他异常处理
            return Result.error("An error occurred while updating project: " + e.getMessage());
        }
    }
    public Result insertProject(Project project) {
        try {
            // 调用Mapper中的insertProject方法插入新项目
            int result = projectMapper.insertProject(project);

            if (result > 0) {
                // 如果插入成功，返回成功的Result对象，并包含新插入的项目信息
                return Result.success("Project inserted successfully");
            } else {
                // 如果插入失败，返回错误的Result对象
                return Result.error("Failed to insert project");
            }
        } catch (Exception e) {
            // 记录异常详情以供调试
            // 可能还需要记录日志或进行其他异常处理
            return Result.error("An error occurred while inserting project: " + e.getMessage());
        }
    }
//    public Result addProject(Project project) {}


//    public Result getProject(int id) {
//        try {
//            Project project = projectMapper.getProjectById(id);
//            if (project != null) {
//                return Result.success(project);
//            } else {
//                return Result.error("project not found with id: " + id);
//            }
//        } catch (Exception e) {
//            // Log the exception details here for debugging purposes
//            return Result.error("An error occurred while fetching project: " + e.getMessage());
//        }
//    }
}
