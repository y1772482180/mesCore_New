package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.TaskDependencyMapper;
import com.hebeutr.mesproj.mapper.TaskMapper;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.Task;
import com.hebeutr.mesproj.model.TaskDependency;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskMapper taskMapper;
    @Autowired
    TaskDependencyMapper taskDependencyMapper;

    public Result getTasksByProjectGroup(int projectGroup) {
        try {
            List<Task> tasks = taskMapper.getTasksByProjectGroup(projectGroup);
            if (tasks != null && !tasks.isEmpty()) {
                return Result.success(tasks);
            } else {
                return Result.error("No tasks found for project group: " + projectGroup);
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            // You may use a logging framework like SLF4J or Java Util Logging
            // For now, we will print the stack trace to stderr
            e.printStackTrace();
            return Result.error("An error occurred while fetching tasks for project group: " + e.getMessage());
        }
    }
    public Result createTask(Task task, List<Integer> dependencyTaskIds,int ProjectGroup) {
        task.setProjectGroup(ProjectGroup);
        try {
            // 插入任务到数据库中
            taskMapper.insertTask(task);

            // 如果有依赖的任务，则插入到 TaskDependency 表中
            if (dependencyTaskIds != null && !dependencyTaskIds.isEmpty()) {
                for (Integer dependencyTaskId : dependencyTaskIds) {
                    TaskDependency taskDependency = new TaskDependency();
                    taskDependency.setTask_id(task.getTask_id());
                    taskDependency.setDependency_task_id(dependencyTaskId);
                    taskDependencyMapper.insertTaskDependency(taskDependency);
                }
            }

            return Result.success("Task created successfully");
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            e.printStackTrace();
            return Result.error("An error occurred while creating the task: " + e.getMessage());
        }
    }

    /**
     * 更新现有 Member 记录
     */
    public Result updateTask(Task task) {
        try {
            int result = taskMapper.updateTask(task);
            if (result > 0) {
                return Result.success("Task updated successfully");
            } else {
                return Result.error("Failed to update Task");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            return Result.error("An error occurred while updating Task: " + e.getMessage());
        }
    }



}
