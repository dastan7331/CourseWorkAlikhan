package service;

import core.*;
import java.time.LocalDate;
import java.util.*;

public class JobManager {

    private List<Job> jobs = new ArrayList<>();
    private Map<Integer, Job> index = new HashMap<>();
    private int idGen = 1;

    public void addStudy(String t, String d, LocalDate date) {
        Job j = new StudyJob(idGen++, t, d, date, JobState.CREATED);
        jobs.add(j);
        index.put(j.getId(), j);
    }

    public void addLife(String t, String d, LocalDate date) {
        Job j = new LifeJob(idGen++, t, d, date, JobState.CREATED);
        jobs.add(j);
        index.put(j.getId(), j);
    }

    public void changeState(int id, JobState state) {
        if (index.containsKey(id)) {
            index.get(id).setState(state);
        }
    }

    public List<Job> all() {
        return jobs;
    }

    public void sort() {
        jobs.sort(Comparator.comparing(Job::getDate));
    }

    public long finishedCount() {
        return jobs.stream().filter(j -> j.getState() == JobState.FINISHED).count();
    }
}