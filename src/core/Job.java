package core;

import java.time.LocalDate;

public abstract class Job {
    private int id;
    private String title;
    private String details;
    private LocalDate date;
    private JobState state;

    public Job(int id, String title, String details, LocalDate date, JobState state) {
        this.id = id;
        this.title = title;
        this.details = details;
        this.date = date;
        this.state = state;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDetails() { return details; }
    public LocalDate getDate() { return date; }
    public JobState getState() { return state; }

    public void setState(JobState state) {
        this.state = state;
    }

    public abstract String type();

    @Override
    public String toString() {
        return id + " | " + title + " | " + date + " | " + state + " | " + type();
    }
}