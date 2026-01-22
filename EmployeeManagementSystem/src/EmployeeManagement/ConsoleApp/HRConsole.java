package EmployeeManagement.ConsoleApp;

import EmployeeManagement.Functionality.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class HRConsole {

    public static void runHRConsole(Scanner scan, HR adminHr, Employee loggedInEmployee) throws Exception {
        int hrChoice;
        Company c = new Company();
        System.out.println("1. Manage Employees");
        System.out.println("2. Personal Info");
        System.out.println("3. Back");
        hrChoice = scan.nextInt();

        if(hrChoice == 3)
            return;

        int manageEmployeesChoice;
        int employeeRoleChoice;
        int chosenDepartment;
        if(hrChoice == 1){ // Manage Employees
            System.out.println("1. Add Employee");
            System.out.println("2. Update Base Salary");
            System.out.println("3. Delete Employee");
            System.out.println("4. View An Employee");
            System.out.println("5. View All Employees");
            System.out.println("6. Back");

            manageEmployeesChoice = scan.nextInt();

            if(manageEmployeesChoice == 1){ // Add Employee

                System.out.println("Choose Role:");
                System.out.println("1. HR");
                System.out.println("2. Developer");
                System.out.println("3. Manager");
                employeeRoleChoice = scan.nextInt();

                if(employeeRoleChoice == 1){ // Adding HR
                    chosenDepartment = employeeRoleChoice;

                    System.out.println("Enter Employee Name:");
                    scan.nextLine();
                    String name = scan.nextLine();
                    System.out.println("Enter Employee Password:");
                    scan.nextLine();
                    String newPassword = scan.nextLine();
                    System.out.println("Enter Employee Base Salary:");
                    double baseSalary = scan.nextDouble();

                    HR newHr = new HR(name, LocalDate.now().minus(Period.of(2, 6, 15)), baseSalary, chosenDepartment, newPassword);
                    adminHr.addNewEmployee(newHr);

                } else if (employeeRoleChoice == 2) { // Adding Developer
                    chosenDepartment = employeeRoleChoice;

                    System.out.println("Enter Employee Name: ");
                    scan.nextLine();
                    String name = scan.nextLine();
                    System.out.println("Enter Employee Password: ");
                    String newPassword = scan.nextLine();
                    System.out.println("Enter Employee Base Salary: ");
                    double baseSalary = scan.nextDouble();

                    Developer newDeveloper = new Developer(name, LocalDate.now(), baseSalary, chosenDepartment, newPassword);
                    adminHr.addNewEmployee(newDeveloper);


                } else if (employeeRoleChoice == 3) { // Adding Manager
                    chosenDepartment = employeeRoleChoice;

                    System.out.println("Enter Employee Name: ");
                    scan.nextLine();
                    String name = scan.nextLine();
                    System.out.println("Enter Employee Password: ");
                    //scan.nextLine();
                    String newPassword = scan.nextLine();
                    System.out.println("Enter Employee Base Salary: ");
                    double baseSalary = scan.nextDouble();

                    Manager newManager = new Manager(name, LocalDate.now(), baseSalary, chosenDepartment, newPassword);
                    adminHr.addNewEmployee(newManager);

                }else{
                    System.out.println("Invalid Choice!");
                }

            }
            else if(manageEmployeesChoice == 2){ // Update Base Salary
                System.out.println("Enter Employee ID: ");
                int id = scan.nextInt();
                System.out.println("Enter New Base Salary: ");
                double newBaseSalary = scan.nextDouble();

                adminHr.updateBaseSalary(id, newBaseSalary);
            }
            else if(manageEmployeesChoice == 3){ // Delete Employee
                System.out.println("Enter Employee ID: ");
                int id = scan.nextInt();

                adminHr.deleteEmployee(id);
            }
            else if(manageEmployeesChoice == 4){ // View An Employee
                System.out.println("Enter Employee ID: ");
                int id = scan.nextInt();

                Company.viewEmployee(id);
            }
            else if(manageEmployeesChoice == 5){ // View All Employees
                Company.viewAllEmployees();
            }else if(manageEmployeesChoice == 6)
                runHRConsole(scan, adminHr, loggedInEmployee);
            else{
                System.out.println("Invalid Choice!");
            }

        }
        else if(hrChoice == 2){ // HR Personal Info
            System.out.println("My Profile: ");
            System.out.println(loggedInEmployee.toString());
            System.out.println("Tenure: ");
            System.out.println(c.calculateEmployeeTenure(loggedInEmployee.getId()));
        }
        else{
            System.out.println("Invalid Choice!");
        }
        runHRConsole(scan, adminHr, loggedInEmployee);
    }
}
