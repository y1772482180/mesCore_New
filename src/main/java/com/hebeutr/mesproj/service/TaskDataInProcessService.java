package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.TaskDataInProcessMapper;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.TaskDataInProcess;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TaskDataInProcessService {
    @Autowired
    private TaskDataInProcessMapper taskDataInProcessMapper;

    public Result getAllTaskDataInProcess() {
        List<TaskDataInProcess> taskDataInProcessList = taskDataInProcessMapper.selectAllTaskDataInProcess();
        if(taskDataInProcessList != null && !taskDataInProcessList.isEmpty()) {
            return Result.success(taskDataInProcessList);
        }
        return Result.error("获取任务数据失败");
    }

    public Result getTaskDataInProcessById(int id) {
        TaskDataInProcess taskDataInProcess = taskDataInProcessMapper.selectTaskDataInProcessById(id);
        if(taskDataInProcess != null) {
            return Result.success(taskDataInProcess);
        }
        return Result.error("获取任务数据失败");
    }

    public Result getTaskDataInProcessByTaskId(int taskId) {
        List<TaskDataInProcess> taskDataInProcessList = taskDataInProcessMapper.selectTaskDataInProcessByTaskId(taskId);
        if(taskDataInProcessList != null && !taskDataInProcessList.isEmpty()) {
            return Result.success(taskDataInProcessList);
        }
        return Result.error("获取任务数据失败");
    }

    public Result insertTaskDataInProcess(TaskDataInProcess taskDataInProcess) {
        try {
            int result = taskDataInProcessMapper.insertTaskDataInProcess(taskDataInProcess);
            if(result > 0) {
                return Result.success("插入任务数据成功");
            }
            else {
                return Result.error("插入任务数据失败");
            }
        }catch (Exception e) {
            return Result.error("插入任务数据失败：" + e.getMessage());
        }
    }

}

