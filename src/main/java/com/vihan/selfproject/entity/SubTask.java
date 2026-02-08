package com.vihan.selfproject.entity;

import jakarta.persistence.*;

@Entity
public class SubTask {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String title;
    private boolean isComplete;

    @ManyToOne
    @JoinColumn(name ="task_id")
    private Task task;

    public SubTask() {}
    public SubTask(String title, boolean isComplete) {
        this.title = title;
        this.isComplete = isComplete;
    }
    public Long getId() {
        return id;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getTitle() {
        return title;
    }
    public void setIsComplete(boolean isComplete) {
        this.isComplete = isComplete;
    }
    public boolean isComplete() {
        return isComplete;
    }
    public void setTask(Task task) {
        this.task = task;
    }
    public Task getTask() {
        return task;
    }



}
