package core;

import java.time.LocalDate;

public class StudyJob extends Job {

    public StudyJob(int id, String title, String details, LocalDate date, JobState state) {
        super(id, title, details, date, state);
    }

    @Override
    public String type() {
        return "STUDY";
    }
}