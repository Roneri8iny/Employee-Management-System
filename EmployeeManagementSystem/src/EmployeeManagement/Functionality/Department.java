package EmployeeManagement.Functionality;

import java.util.ArrayList;

public class Department {

    int id;
    String name;
    static int nextId = 1;

    public ArrayList<Employee> employees = new ArrayList<>();
    public ArrayList<Project> projects = new ArrayList<>();

    public Department(String name) {
        this.name = name;
        this.id = nextId;
        nextId++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public static void resetNextId(int value) {
        nextId = value;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<Project> getProjects() {
        return projects;
    }
//public void
}
