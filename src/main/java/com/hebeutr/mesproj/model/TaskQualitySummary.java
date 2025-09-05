package com.hebeutr.mesproj.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.IOException;
import java.util.Date;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TaskQualitySummary {
    private Integer id;
    private int taskId;
    private Integer totalRecords;
    private Integer passCount;
    private Integer failCount;

    private float passRate;

    private Map<String, Integer> defectDistribution;
    private Float avgMeasurement;
    private Float stdDevMeasurement;
    private Float minMeasurement;
    private Float maxMeasurement;
    private Map<String, OperatorSummary> operatorSummary;
    private Date createdAt;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class OperatorSummary {
        private Integer processedRecords;
        private Float passRate;
    }

    // Utility method to parse JSON string to Map for defectDistribution and operatorSummary fields
    public static <T> T jsonToMap(String jsonString, TypeReference<T> typeRef) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(jsonString, typeRef);
        } catch (IOException e) {
            throw new RuntimeException("Error parsing JSON", e);
        }
    }

    // Utility method to convert Map to JSON string for defectDistribution and operatorSummary fields
    public static String mapToJson(Object object) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writeValueAsString(object);
        } catch (IOException e) {
            throw new RuntimeException("Error converting to JSON", e);
        }
    }

    public float getPassRate() {
        return passRate;
    }

    public void setPassRate(float passRate) {
        this.passRate = passRate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public Integer getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(Integer totalRecords) {
        this.totalRecords = totalRecords;
    }

    public Integer getPassCount() {
        return passCount;
    }

    public void setPassCount(Integer passCount) {
        this.passCount = passCount;
    }

    public Integer getFailCount() {
        return failCount;
    }

    public void setFailCount(Integer failCount) {
        this.failCount = failCount;
    }

    public Map<String, Integer> getDefectDistribution() {
        return defectDistribution;
    }

    public void setDefectDistribution(Map<String, Integer> defectDistribution) {
        this.defectDistribution = defectDistribution;
    }

    public Float getAvgMeasurement() {
        return avgMeasurement;
    }

    public void setAvgMeasurement(Float avgMeasurement) {
        this.avgMeasurement = avgMeasurement;
    }

    public Float getStdDevMeasurement() {
        return stdDevMeasurement;
    }

    public void setStdDevMeasurement(Float stdDevMeasurement) {
        this.stdDevMeasurement = stdDevMeasurement;
    }

    public Float getMinMeasurement() {
        return minMeasurement;
    }

    public void setMinMeasurement(Float minMeasurement) {
        this.minMeasurement = minMeasurement;
    }

    public Float getMaxMeasurement() {
        return maxMeasurement;
    }

    public void setMaxMeasurement(Float maxMeasurement) {
        this.maxMeasurement = maxMeasurement;
    }

    public Map<String, OperatorSummary> getOperatorSummary() {
        return operatorSummary;
    }

    public void setOperatorSummary(Map<String, OperatorSummary> operatorSummary) {
        this.operatorSummary = operatorSummary;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "TaskQualitySummary{" +
                "id=" + id +
                ", taskId='" + taskId + '\'' +
                ", totalRecords=" + totalRecords +
                ", passCount=" + passCount +
                ", failCount=" + failCount +
                ", passRate=" + passRate +
                ", defectDistribution=" + defectDistribution +
                ", avgMeasurement=" + avgMeasurement +
                ", stdDevMeasurement=" + stdDevMeasurement +
                ", minMeasurement=" + minMeasurement +
                ", maxMeasurement=" + maxMeasurement +
                ", operatorSummary=" + operatorSummary +
                ", createdAt=" + createdAt +
                '}';
    }
}
