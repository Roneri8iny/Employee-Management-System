/*
 * Copyright (c) 2026 Raneem AbdelRazek. All rights reserved.
 *  This project, including its source code,  and design, is the intellectual property of Raneem AbdelRazek.
 *  Unauthorized copying, modification, distribution, or use of this software, in whole or in part, is strictly prohibited
 *  without prior written permission.
 */

import EmployeeManagement.ConsoleApp.*;
import EmployeeManagement.FileManagement.FileSystem;
import EmployeeManagement.Functionality.Company;
import EmployeeManagement.Functionality.Department;
import EmployeeManagement.Functionality.Employee;
import EmployeeManagement.Functionality.HR;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws Exception {


    //SwingUtilities.invokeLater(MainFrame::new);
    FileSystem.loadDepartments("departments.csv");
    FileSystem.loadEmployees("employees.csv");
    FileSystem.loadProjects("projects.csv");
    FileSystem.loadTasks("tasks.csv");
    FileSystem.linkEmployeesToDepartments();
    HR adminHr = null;
    // FIRST RUN ONLY (if files were empty)
    if (Company.departments.isEmpty()) {

        Company.departments.add(new Department(Departments.HR.name()));
        Company.departments.add(new Department(Departments.DEVELOPMENT.name()));
        Company.departments.add(new Department(Departments.MANAGEMENT.name()));

        adminHr = new HR("Ahmad Adel", LocalDate.now(), 15000, 1, "12345");
        adminHr.addNewEmployee(adminHr);
    }
    int welcomeChoice;
    int employeeTypeChoice;
    int employeeId;
    String password;

    do{
        Scanner scan = new Scanner(System.in);
        System.out.println("Welcome to Our Employee Management System");
        System.out.println("Please Choose:");
        System.out.println("1. View Company Info.");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        welcomeChoice = scan.nextInt();

        if(welcomeChoice == 1){ // Company Info

            CompanyInfoConsole.runCompanyInfoConsole(scan);
        }
        else if(welcomeChoice == 2){ // Login

            System.out.println("Are you a/an \n 1. Manager \n 2. Developer \n 3. HR");
            employeeTypeChoice =  scan.nextInt();
            System.out.println("Please Enter your Employee ID : ");
            employeeId = scan.nextInt();
            System.out.println("Please Enter your Password : ");
            scan.nextLine();
            password = scan.nextLine();
            Employee loggedInEmployee = Company.sortAndFindEmployee(employeeId);
            boolean loginSucceeded = Company.confirmLogin(employeeId, password);

            if(employeeTypeChoice == 1 && loginSucceeded){ // Manager Path

                ManagerConsole.runManagerConsole(scan, loggedInEmployee);
            }
            else if(employeeTypeChoice == 2 && loginSucceeded){ // Developer path

                DeveloperConsole.runDeveloperConsole(scan, loggedInEmployee);
            }
            else if(employeeTypeChoice == 3 && loginSucceeded) { // HR path
                if(Company.departments.isEmpty())
                    HRConsole.runHRConsole(scan, adminHr, loggedInEmployee);
                else{
                    HRConsole.runHRConsole(scan, (HR)loggedInEmployee, loggedInEmployee);
                }
            }else{
                System.out.println("Invalid Choice!");
            }
        }
        else if(welcomeChoice > 3){
            System.out.println("Invalid Choice!");
        }
    }while(welcomeChoice != 3);

    FileSystem.saveDepartments("departments.csv");
    FileSystem.saveEmployees("employees.csv");
    FileSystem.saveProjects("projects.csv");
    FileSystem.saveTasks("tasks.csv");
    System.out.println("Exited Program...");


}
