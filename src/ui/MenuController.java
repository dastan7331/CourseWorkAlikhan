package ui;

import service.JobManager;
import core.JobState;
import java.time.LocalDate;
import java.util.Scanner;

public class MenuController {

    private JobManager manager;
    private Scanner sc = new Scanner(System.in);

    public MenuController(JobManager manager) {
        this.manager = manager;
    }

    public void run() {
        while (true) {
            System.out.println("\n1 Study Job");
            System.out.println("2 Life Job");
            System.out.println("3 Show");
            System.out.println("4 Change State");
            System.out.println("5 Sort");
            System.out.println("6 Finished Count");
            System.out.println("7 Exit");

            int c = Integer.parseInt(sc.nextLine());

            switch (c) {
                case 1 -> addStudy();
                case 2 -> addLife();
                case 3 -> manager.all().forEach(System.out::println);
                case 4 -> change();
                case 5 -> manager.sort();
                case 6 -> System.out.println(manager.finishedCount());
                case 7 -> System.exit(0);
            }
        }
    }

    private void addStudy() {
        System.out.print("Title: ");
        String t = sc.nextLine();

        System.out.print("Details: ");
        String d = sc.nextLine();

        System.out.print("Date YYYY-MM-DD: ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        manager.addStudy(t, d, date);
    }

    private void addLife() {
        System.out.print("Title: ");
        String t = sc.nextLine();

        System.out.print("Details: ");
        String d = sc.nextLine();

        System.out.print("Date YYYY-MM-DD: ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        manager.addLife(t, d, date);
    }

    private void change() {
        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("State (CREATED, ACTIVE, FINISHED): ");
        JobState st = JobState.valueOf(sc.nextLine());

        manager.changeState(id, st);
    }
}