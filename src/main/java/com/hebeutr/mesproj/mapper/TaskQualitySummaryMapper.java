package com.hebeutr.mesproj.mapper;

import com.hebeutr.mesproj.model.TaskQualitySummary;
import org.apache.ibatis.annotations.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;

@Mapper
public interface TaskQualitySummaryMapper {

    @Select("SELECT * FROM task_quality_summary WHERE id = #{id}")
    TaskQualitySummary selectById(Integer id);

    @Select("SELECT * FROM task_quality_summary WHERE TASK_ID = #{taskId}")
    TaskQualitySummary selectByTaskId(Integer taskId);

    @Select("SELECT * FROM task_quality_summary")
    List<TaskQualitySummary> selectAll();

    @Insert("INSERT INTO task_quality_summary (task_id, total_records, pass_count, fail_count, " +
            "pass_rate, defect_distribution, avg_measurement, std_dev_measurement, min_measurement, " +
            "max_measurement, operator_summary) VALUES " +
            "(#{taskId}, #{totalRecords}, #{passCount}, #{failCount}, #{passRate}, #{defectDistribution, typeHandler=com.hebeutr.mesproj.config.JsonTypeHandler}, " +
            "#{avgMeasurement}, #{stdDevMeasurement}, #{minMeasurement}, #{maxMeasurement}, " +
            "#{operatorSummary, typeHandler=com.hebeutr.mesproj.config.JsonTypeHandler})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(TaskQualitySummary summary);

    @Update("UPDATE task_quality_summary SET task_id=#{taskId}, total_records=#{totalRecords}, " +
            "pass_count=#{passCount}, fail_count=#{failCount}, pass_rate=#{passRate}, " +
            "defect_distribution=#{defectDistribution, typeHandler=com.hebeutr.mesproj.config.JsonTypeHandler}, " +
            "avg_measurement=#{avgMeasurement}, std_dev_measurement=#{stdDevMeasurement}, " +
            "min_measurement=#{minMeasurement}, max_measurement=#{maxMeasurement}, " +
            "operator_summary=#{operatorSummary, typeHandler=com.hebeutr.mesproj.config.JsonTypeHandler} " +
            "WHERE id=#{id}")
    int update(TaskQualitySummary summary);

    @Delete("DELETE FROM task_quality_summary WHERE id = #{id}")
    int deleteById(Integer id);
}