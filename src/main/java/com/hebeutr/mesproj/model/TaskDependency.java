package com.hebeutr.mesproj.model;

public class TaskDependency {

    private int task_id;
    private int dependency_task_id;

    public int getTask_id() {
        return task_id;
    }

    public void setTask_id(int task_id) {
        this.task_id = task_id;
    }

    public int getDependency_task_id() {
        return dependency_task_id;
    }

    public void setDependency_task_id(int dependency_task_id) {
        this.dependency_task_id = dependency_task_id;
    }

    @Override
    public String toString() {
        return "TaskDependency{" +
                "task_id=" + task_id +
                ", dependency_task_id=" + dependency_task_id +
                '}';
    }
}
