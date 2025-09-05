package com.hebeutr.mesproj.mapper;
import com.hebeutr.mesproj.model.TaskDataInProcess;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TaskDataInProcessMapper {

    @Insert("INSERT INTO TaskDataInProcess (task_id, task_name, inspection_type, inspection_date, defect_type, operator_id, notes) " +
            "VALUES (#{taskId}, #{taskName}, #{inspectionType}, #{inspectionDate}, #{defectType}, #{operatorId}, #{notes})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertTaskDataInProcess(TaskDataInProcess taskData);

    @Update("UPDATE TaskDataInProcess SET task_name=#{taskName}, inspection_type=#{inspectionType}, " +
            "inspection_date=#{inspectionDate}, defect_type=#{defectType}, operator_id=#{operatorId}, notes=#{notes} WHERE id=#{id}")
    int updateTaskDataInProcess(TaskDataInProcess taskData);

    @Delete("DELETE FROM TaskDataInProcess WHERE id=#{id}")
    int deleteTaskDataInProcess(int id);

    @Delete("DELETE FROM TaskDataInProcess WHERE task_id=#{taskId}")
    int deleteTaskDataInProcessByTaskId(int taskId);

    @Select("SELECT * FROM TaskDataInProcess WHERE id=#{id}")
    TaskDataInProcess selectTaskDataInProcessById(int id);

    @Select("SELECT * FROM TaskDataInProcess WHERE task_id=#{taskId}")
    List<TaskDataInProcess> selectTaskDataInProcessByTaskId(int taskId);

    @Select("SELECT * FROM TaskDataInProcess")
    List<TaskDataInProcess> selectAllTaskDataInProcess();



}
