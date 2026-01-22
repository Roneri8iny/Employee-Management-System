package EmployeeManagement.Functionality;

import java.time.LocalDate;
import java.util.*;

public class Manager extends Employee{

    double transportationAllowance = 1500;
    double baseSalary;
    double netSalary;

    public Manager( String name, LocalDate joinDate, double baseSalary, int departmentID, String password) {
        super(name, joinDate,departmentID, password );
        this.setBaseSalary(baseSalary);
    }

    // Create Projects
    public void createProject(String projectName, int departmentId){

        Optional<Department> dept = Company.sortAndFindDepartment(departmentId);
        dept.ifPresent(department -> department.getProjects().add(new Project(projectName)));

        System.out.println("Project Created Successfully!");
    }

    // Update Project Name
    public void updateProjectName(int projectId, String newName, int departmentID) throws Exception {

        Project projectToUpdate = sortAndFindProject(projectId, departmentID);
        if(projectToUpdate != null) {
            projectToUpdate.name = newName;

            System.out.println("Project Name Updated Successfully!");
        }
        else
            throw new Exception("Project Not Found!");
    }

    // Delete Project
    public void deleteProject(int projectId, int departmentID) throws Exception {

        Project projectToDelete = sortAndFindProject(projectId, departmentID);
        Optional<Department> department = Company.sortAndFindDepartment(departmentID);
        if(projectToDelete != null) {
            if (department.isPresent()) {
                Department dept = department.get();
                dept.projects.remove(projectToDelete);
                System.out.println("Project Deleted Successfully!");
            }
        }
        else
            throw new Exception("Project Not Found!");
    }

    // Assign Employees To Projects
    public void assignEmployeeToProject(int projectId, int employeeId, int departmentID) throws Exception {

        Employee employee = Company.sortAndFindEmployee(employeeId);
        Project project = sortAndFindProject(projectId, departmentID);
        Optional<Department> department = Company.sortAndFindDepartment(departmentID);
        if(project != null) {
            //Department.projects.remove(projectToDelete);
            if (department.isPresent()) {
                Department dept = department.get();
                Objects.requireNonNull(dept.projects.stream().filter(p -> p.getId() == projectId).findFirst()
                        .orElse(null)).assignedEmployees.add(employee);
                System.out.println("Employee Assigned to Project Successfully!");
            }

            //project.assignedEmployees.add(employee);

        }
        else
            throw new Exception("Project Not Found!");
    }

    // Create Task
    public void createTask(int projectId, String taskTitle, int departmentID) throws Exception {

        Project project = sortAndFindProject(projectId, departmentID);
        if(project != null)
            project.addTask(taskTitle);
        else
            throw new Exception("Project Not Found!");
    }

    // Update Task
    public void updateTaskTitle(int projectId, String taskTitle, int taskId, int departmentID) throws Exception {

        Project project = sortAndFindProject(projectId, departmentID);
        if(project != null)
            project.updateTaskTitle(taskId, taskTitle);
        else
            throw new Exception("Project Not Found!");
    }

    public void updateTaskStatus(int projectId, int taskId, TaskStatus status, int departmentID) throws Exception {

        Project project = sortAndFindProject(projectId, departmentID);
        if(project != null){
            if (status == TaskStatus.PROPOSED)
                project.setTaskProposed(taskId);
            else if (status == TaskStatus.ACTIVE)
                project.setTaskActive(taskId);
            else if (status == TaskStatus.RESOLVED)
                project.setTaskResolved(taskId);
            else
                throw new Exception("Task Status is Invalid!");
        }
        else
            throw new Exception("Project Not Found!");
    }

    // Delete Task
    public void deleteTask(int projectId, int taskId, int departmentID) throws Exception {

        Project project = sortAndFindProject(projectId, departmentID);
        if(project != null)
            project.deleteTask(taskId);
        else
            throw new Exception("Project Not Found!");
    }

    // View a Project with its Details
    public void viewProjectByID(int projectId, int departmentID){

        Project project = sortAndFindProject(projectId, departmentID);
        System.out.println("Project ID: " + project.id + " Project Name: " + project.name);
        System.out.println("Project's Tasks:");
        project.tasks.forEach(e -> System.out.println(e.toString()));
        project.assignedEmployees.forEach(Employee::employeePublicInfo);
    }



    public static Project binarySearchByProjectId(int id, int departmentID) {

    Optional<Department> department = Company.sortAndFindDepartment(departmentID);
    if (department.isPresent()) {
        Department dept = department.get();
        int left = 0;
        int right = dept.projects.size() - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int midId = dept.projects.get(mid).id;

            if (midId == id) {
                return dept.projects.get(mid);
            } else if (midId < id) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

    }

    return null;
}

    public static Project sortAndFindProject(int projectId, int departmentID){

        Optional<Department> department = Company.sortAndFindDepartment(departmentID);
        if (department.isPresent()) {
            Department dept = department.get();
            Comparator<Project> comp = Comparator.comparingInt(project -> project.id);
            Collections.sort(dept.projects, comp);
            return binarySearchByProjectId(projectId, departmentID);
        }
        return null;
    }

    @Override
    public String toString() {

        return "Employee Info { ID: " + this.getId() + " Name: " + this.name + " Join Date: " +
                this.joinDate + " Base Salary: " + this.joinDate + " Net Salary: " + this.netSalary +
                " Department Name: Management";
    }

    @Override
    protected double calculateSalary() {
        return super.calculateSalary();
    }
}
