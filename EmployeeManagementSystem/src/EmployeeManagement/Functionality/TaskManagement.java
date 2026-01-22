package EmployeeManagement.Functionality;

public interface TaskManagement {

    void addTask(String title);
    void deleteTask(int taskId) throws Exception;
    void updateTaskTitle(int taskId, String newTitle) throws Exception;
    void setTaskActive(int taskId) throws Exception;
    void setTaskProposed(int taskId) throws Exception;
    void setTaskResolved(int taskId) throws Exception;
}
