package EmployeeManagement.Functionality;

import java.util.*;

public class Project implements TaskManagement {

    int id;
    String name;
    static int nextId = 1;
    ArrayList<Employee> assignedEmployees = new ArrayList<>();
    public ArrayList<Task> tasks = new ArrayList<>();

    public Project(String name) {
        this.name = name;
        this.id = nextId;
        nextId++;
    }

    @Override
    public void addTask(String title) {
        Task newTask = new Task(title, TaskStatus.PROPOSED);
        tasks.add(newTask);
    }

    @Override
    public void deleteTask(int taskId) throws Exception {
        Task taskToDelete = sortAndFindTask(taskId, this.tasks);
        if(taskToDelete != null)
            tasks.remove(taskToDelete);
        else
            throw new Exception("Task Not Found!");
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public void updateTaskTitle(int taskId, String newTitle) throws Exception {
        Task taskToUpdate = sortAndFindTask(taskId, this.tasks);
        if(taskToUpdate != null)
            taskToUpdate.title = newTitle;
        else
            throw new Exception("Task Not Found!");
    }

    @Override
    public void setTaskActive(int taskId) throws Exception {
        Task taskToUpdate = sortAndFindTask(taskId, this.tasks);
        if(taskToUpdate != null)
            taskToUpdate.status = TaskStatus.ACTIVE;
        else
            throw new Exception("Task Not Found!");
    }

    @Override
    public void setTaskProposed(int taskId) throws Exception {
        Task taskToUpdate = sortAndFindTask(taskId, this.tasks);
        if(taskToUpdate != null)
            taskToUpdate.status = TaskStatus.PROPOSED;
        else
            throw new Exception("Task Not Found!");
    }

    @Override
    public void setTaskResolved(int taskId) throws Exception {
        Task taskToUpdate = sortAndFindTask(taskId, this.tasks);
        if(taskToUpdate != null)
            taskToUpdate.status = TaskStatus.RESOLVED;
        else
            throw new Exception("Task Not Found!");
    }

    public void setId(int id) {
        this.id = id;
    }

    public static Task binarySearchByTaskId(int id, ArrayList<Task> tasks) {

        int left = 0;
        int right = tasks.size() - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int midId = tasks.get(mid).id;

            if (midId == id) {
                return tasks.get(mid);
            } else if (midId < id) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }

    public static Task sortAndFindTask(int taskId, ArrayList<Task> tasks){

        Comparator<Task> comp = Comparator.comparingInt(task -> task.id);
        Collections.sort(tasks, comp);
        return binarySearchByTaskId(taskId, tasks);
    }

    public static void resetNextId(int value) {
        nextId = value;
    }

    public ArrayList<Employee> getAssignedEmployees() {
        return assignedEmployees;
    }
}
