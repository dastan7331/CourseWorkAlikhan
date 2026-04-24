package app;

import service.JobManager;
import ui.MenuController;

public class Main {
    public static void main(String[] args) {
        JobManager jm = new JobManager();
        MenuController ui = new MenuController(jm);
        ui.run();
    }
}