package EmployeeManagement.ConsoleApp;

import EmployeeManagement.Functionality.Company;

import java.util.Scanner;

public class CompanyInfoConsole {

    public static void runCompanyInfoConsole(Scanner scan){

        int companyInfoChoice;

        System.out.println("1. View Total Company Salary");
        System.out.println("2. Sort Employees By Join Date");
        System.out.println("3. Sort Employees By Salary");
        System.out.println("4. Calculate Average Salary Per Department");
        System.out.println("5. Group Employees By Department");
        System.out.println("6. Back");

        companyInfoChoice = scan.nextInt();

        if(companyInfoChoice == 6)
            return;
        if(companyInfoChoice == 1){
            System.out.println("Total Company Salary: " + Company.calculateTotalCompanySalary());
        } else if (companyInfoChoice == 2) {
            System.out.println("Sorted Employees By Join Date");
            Company.sortEmployeesByJoinDate().forEach(e -> System.out.println("Employee ID" +
                    e.getId() +  " Employee Name: " + e.getName() + " Employee Join Date" + e.getJoinDate()));
        } else if (companyInfoChoice == 3) {
            System.out.println("Sorted Employees By Salary");
            Company.sortEmployeesBySalary().forEach(e -> System.out.println("Employee ID" +
                    e.getId() + " Employee Name: " + e.getName() + " Employee Net Salary" + e.getNetSalary()));
        } else if (companyInfoChoice == 4) {
            Company.calculateAverageDepartmentSalary().forEach((departmentID,average)  -> System.out.println("Department ID" +
                    departmentID  + " Average Salary" + average));
        }else if(companyInfoChoice == 5){
            System.out.println("Grouped Employees By Department");
            Company.groupEmployeesByDepartment().forEach((deptID, employees) -> {

                System.out.println("Department ID: " + deptID);
                employees.forEach(employee -> System.out.println("Employee ID: " +
                        employee.getId() + " Employee Name: " + employee.getName()));
            });
        }else{
            System.out.println("Invalid Choice!");
        }

        runCompanyInfoConsole(scan);
    }
}
