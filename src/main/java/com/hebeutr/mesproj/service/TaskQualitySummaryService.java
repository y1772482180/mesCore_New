package com.hebeutr.mesproj.service;

import com.hebeutr.mesproj.mapper.TaskDataInProcessMapper;
import com.hebeutr.mesproj.mapper.TaskQualitySummaryMapper;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.TaskDataInProcess;
import com.hebeutr.mesproj.model.TaskQualitySummary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

// ... 其他导入 ...

@Service
public class TaskQualitySummaryService {
    @Autowired
    private TaskDataInProcessMapper taskDataInProcessMapper;

    @Autowired
    private TaskQualitySummaryMapper taskQualitySummaryMapper;
    // ... 其他方法 ...

    private float calculateAvgMeasurement(List<Float> measurements) {
        if (measurements == null || measurements.isEmpty()) {
            // 根据业务需求选择返回 0 或抛出异常
            return 0.0f; // 或者 throw new IllegalArgumentException("Measurements list is empty");
        }

        OptionalDouble average = measurements.stream()
                .mapToDouble(Float::doubleValue)
                .average();

        return (float) average.orElse(0.0f);
    }

    public Result generateSummary(int taskId) {
        List<TaskDataInProcess> dataInProcesses = taskDataInProcessMapper.selectTaskDataInProcessByTaskId(taskId);

        if (dataInProcesses == null || dataInProcesses.isEmpty()) {
            return Result.error("没有数据"); // 或者抛出异常
        }

        TaskQualitySummary summary = new TaskQualitySummary();
        summary.setTaskId(taskId);
        summary.setTotalRecords(dataInProcesses.size());
        summary.setCreatedAt(new Date());

        // 计算通过/失败计数
        long passCount = dataInProcesses.stream()
                .filter(this::isPass)
                .count();
        long failCount = dataInProcesses.size() - passCount;
        summary.setPassCount((int) passCount);
        summary.setFailCount((int) failCount);

        // 计算通过率
        float passRate = dataInProcesses.isEmpty() ? 0 : (float) passCount / dataInProcesses.size();
        summary.setPassRate(passRate);

        // 统计缺陷分布
        Map<String, Integer> defectDistribution = dataInProcesses.stream()
                .filter(data -> !isPass(data))
                .collect(Collectors.groupingBy(TaskDataInProcess::getDefectType, Collectors.summingInt(e -> 1)));
        summary.setDefectDistribution(defectDistribution);

        // 计算测量值的平均、标准差、最小、最大
        List<Float> measurements = dataInProcesses.stream()
                .map(data -> {
                    try {
                        return Float.parseFloat(data.getInspectionDate()); // 假设 inspectionData 是字符串形式的浮点数
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toList());

        if (!measurements.isEmpty()) {
            float avgMeasurement = calculateAvgMeasurement(measurements);
            float stdDevMeasurement = calculateStandardDeviation(measurements, avgMeasurement);
            float minMeasurement = Collections.min(measurements);
            float maxMeasurement = Collections.max(measurements);

            summary.setAvgMeasurement(avgMeasurement);
            summary.setStdDevMeasurement(stdDevMeasurement);
            summary.setMinMeasurement(minMeasurement);
            summary.setMaxMeasurement(maxMeasurement);
        }

        // 操作员摘要
        Map<String, TaskQualitySummary.OperatorSummary> operatorSummaries = dataInProcesses.stream()
                .collect(Collectors.groupingBy(TaskDataInProcess::getOperatorId))
                .entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> {
                            long processedRecords = entry.getValue().size();
                            long passed = entry.getValue().stream()
                                    .filter(this::isPass)
                                    .count();
                            float operatorPassRate = entry.getValue().isEmpty() ? 0 : (float) passed / entry.getValue().size();
                            return new TaskQualitySummary.OperatorSummary((int) processedRecords, operatorPassRate);
                        }
                ));
        summary.setOperatorSummary(operatorSummaries);

        try{
            int result= taskQualitySummaryMapper.insert(summary);
            if(result>0){
                taskDataInProcessMapper.deleteTaskDataInProcessByTaskId(taskId);
                return Result.success("生成成功");
            }
            else {
                return Result.error("生成失败");
            }
        }catch (Exception e){
            return Result.error("生成失败"+e.getMessage());
        }
        //return summary;
    }

    private boolean isPass(TaskDataInProcess data) {
        return Objects.equals(data.getDefectType(), "无") || data.getDefectType() == null;
    }

    private float calculateStandardDeviation(List<Float> values, float mean) {
        double variance = values.stream()
                .mapToDouble(val -> Math.pow(val - mean, 2))
                .average()
                .orElse(0.0);
        return (float) Math.sqrt(variance);
    }

    // 新增方法：专门用于计算平均值
//    private float calculateAvgMeasurement(List<Float> measurements) {
//        if (measurements == null || measurements.isEmpty()) {
//            // 根据业务需求选择返回 0 或抛出异常
//            return 0.0f; // 或者 throw new IllegalArgumentException("Measurements list is empty");
//        }
//
//        OptionalDouble average = measurements.stream()
//                .mapToDouble(Float::doubleValue)
//                .average();
//
//        return average.orElse(0.0f);
//    }

    public Result getAllTaskQualitySummary() {
        List<TaskQualitySummary> summaryList = taskQualitySummaryMapper.selectAll();
        if(summaryList!=null && !summaryList.isEmpty()){
            return Result.success(summaryList);
        }
        return Result.error("查询任务总结失败");
    }

    public Result getTaskQualitySummaryByTaskId(Integer taskId) {
        TaskQualitySummary summary = taskQualitySummaryMapper.selectByTaskId(taskId);
        if(summary!=null){
            return Result.success(summary);
        }
        return Result.error("查询任务总结失败");
    }
}