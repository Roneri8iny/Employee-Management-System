package EmployeeManagement.Functionality;

public class Task {

    int id;
    String title;
    TaskStatus status;
    static private int nextId = 1;

    public Task(String title,  TaskStatus status) {
        this.title = title;
        this.id = nextId;
        this.status = status;
        nextId++;
    }

    @Override
    public String toString() {
        return "Task ID: " + this.id + " Task Title: " + this.title +
                " Task Status: " + this.status;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public static void resetNextId(int value) {
        nextId = value;
    }

    public void setId(int id) {
        this.id = id;
    }
}
