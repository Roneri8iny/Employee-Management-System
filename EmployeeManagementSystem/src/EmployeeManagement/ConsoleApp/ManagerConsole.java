package EmployeeManagement.ConsoleApp;

import EmployeeManagement.Functionality.Company;
import EmployeeManagement.Functionality.Employee;
import EmployeeManagement.Functionality.Manager;
import EmployeeManagement.Functionality.TaskStatus;

import java.util.Scanner;

public class ManagerConsole {

    public static void runManagerConsole(Scanner scan, Employee loggedInEmployee) throws Exception {

        int managerChoice;
        System.out.println("1. Manage Projects");
        System.out.println("2. Personal Info");
        System.out.println("3. Back");
        managerChoice = scan.nextInt();

        if(managerChoice == 3)
            return;

        Company c = new Company();
        if(managerChoice == 1){ // Manage Projects
            int manageProjectsChoice;
            System.out.println("1. Create Project");
            System.out.println("2. Update Project Name");
            System.out.println("3. Delete Project");
            System.out.println("4. Assign Employee to Project");
            System.out.println("5. Create Task");
            System.out.println("6. Update Task Title");
            System.out.println("7. Update Task Status");
            System.out.println("8. Delete Task");
            System.out.println("9. View Project Details");
            System.out.println("10. Back");
            manageProjectsChoice = scan.nextInt();

            if(manageProjectsChoice == 1){ // Create Project
                System.out.print("Enter Department ID: ");
                int departmentId = scan.nextInt();
                System.out.print("Enter Project Name: ");
                scan.nextLine();
                String projectName = scan.nextLine();
                if(loggedInEmployee instanceof Manager){
                    ((Manager) loggedInEmployee).createProject(projectName, departmentId);
                }

            } else if (manageProjectsChoice == 2) { // Update Project Name
                System.out.println("Enter Project ID: ");
                int projectId = scan.nextInt();
                System.out.println("Enter Department ID: ");
                int departmentId = scan.nextInt();
                System.out.println("Enter New Project Name: ");
                scan.nextLine();
                String newProjectName = scan.nextLine();
                if(loggedInEmployee instanceof Manager){
                    ((Manager) loggedInEmployee).updateProjectName(projectId, newProjectName, departmentId);
                }

            } else if (manageProjectsChoice == 3) { // Delete Project
                System.out.println("Enter Department ID: ");
                int departmentId = scan.nextInt();
                System.out.println("Enter Project ID: ");
                int projectId = scan.nextInt();
                if(loggedInEmployee instanceof Manager){
                    ((Manager) loggedInEmployee).deleteProject(projectId, departmentId);
                }

            } else if (manageProjectsChoice == 4) { // Assign Employee to Project
                System.out.println("Enter Department ID: ");
                int departmentId = scan.nextInt();
                System.out.println("Enter Project ID: ");
                int projectId = scan.nextInt();
                System.out.println("Enter Employee ID: ");
                int employeeIdToBeAssigned = scan.nextInt();
                if(loggedInEmployee instanceof Manager){
                    ((Manager) loggedInEmployee).assignEmployeeToProject(projectId, employeeIdToBeAssigned, departmentId);
                }

            } else if (manageProjectsChoice == 5) { // Create Task
                System.out.println("Enter Department ID: ");
                int departmentId = scan.nextInt();
                System.out.println("Enter Project ID: ");
                int projectId = scan.nextInt();
                System.out.println("Enter Task Title: ");
                scan.nextLine();
                String taskTitle = scan.nextLine();
                if(loggedInEmployee instanceof Manager){
                    ((Manager) loggedInEmployee).createTask(projectId, taskTitle, departmentId);
                }

            } else if (manageProjectsChoice == 6) { // Update Task Title
                System.out.println("Enter Department ID: ");
                int departmentId = scan.nextInt();
                System.out.println("Enter Project ID: ");
                int projectId = scan.nextInt();
                System.out.println("Enter New Task Title: ");
                scan.nextLine();
                String newTaskTitle = scan.nextLine();
                System.out.println("Enter Task ID: ");
                int taskId = scan.nextInt();
                if(loggedInEmployee instanceof Manager){
                    ((Manager) loggedInEmployee).updateTaskTitle(projectId, newTaskTitle, taskId, departmentId);
                }

            }else if (manageProjectsChoice == 7){ // Update Task Status
                System.out.println("Enter Department ID: ");
                int departmentId = scan.nextInt();
                System.out.println("Enter Project ID: ");
                int projectId = scan.nextInt();
                System.out.println("Enter Task ID: ");
                int taskId = scan.nextInt();
                TaskStatus status = null;
                int statusChoice;
                System.out.println("Choose Task Status: ");
                System.out.println("1. Active");
                System.out.println("2. Resolved");
                statusChoice = scan.nextInt();
                if(statusChoice == 1){
                    status = TaskStatus.ACTIVE;

                } else if (statusChoice == 2) {
                    status = TaskStatus.RESOLVED;

                }else {
                    System.out.println("Invalid Choice!");
                }
                if(loggedInEmployee instanceof Manager){
                    ((Manager) loggedInEmployee).updateTaskStatus(projectId, taskId, status, departmentId);
                }

            } else if (manageProjectsChoice == 8) { // Delete Task
                System.out.println("Enter Department ID: ");
                int departmentId = scan.nextInt();
                System.out.println("Enter Project ID: ");
                int projectId = scan.nextInt();
                System.out.println("Enter Task ID: ");
                int taskId = scan.nextInt();
                if(loggedInEmployee instanceof Manager){
                    ((Manager) loggedInEmployee).deleteTask(projectId, taskId, departmentId);
                }

            } else if (manageProjectsChoice == 9) { // View Project Details
                System.out.println("Enter Department ID: ");
                int departmentId = scan.nextInt();
                System.out.println("Enter Project ID: ");
                int projectId = scan.nextInt();
                if(loggedInEmployee instanceof Manager){
                    ((Manager) loggedInEmployee).viewProjectByID(projectId, departmentId);
                }

            } else {
                System.out.println("Invalid Choice!");
            }
        }
        else if(managerChoice == 2){ // Manager Personal Info
            System.out.println("My Profile: ");
            System.out.println(loggedInEmployee.toString());
            System.out.println("Tenure: ");
            System.out.println(c.calculateEmployeeTenure(loggedInEmployee.getId()));
        }
        else{
            System.out.println("Invalid Choice!");
        }
        runManagerConsole(scan, loggedInEmployee);
    }
}
