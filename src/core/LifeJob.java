package core;

import java.time.LocalDate;

public class LifeJob extends Job {

    public LifeJob(int id, String title, String details, LocalDate date, JobState state) {
        super(id, title, details, date, state);
    }

    @Override
    public String type() {
        return "LIFE";
    }
}