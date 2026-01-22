package EmployeeManagement.ConsoleApp;

import EmployeeManagement.Functionality.Company;
import EmployeeManagement.Functionality.Employee;

import java.util.Scanner;

public class DeveloperConsole {

    public static void runDeveloperConsole(Scanner scan, Employee loggedInEmployee){

        int developerChoice;
        Company c = new Company();
        //System.out.println("1. View Tasks");
        System.out.println("1. Personal Info");
        System.out.println("2. Back");

        developerChoice = scan.nextInt();

        if(developerChoice == 2)
            return;

        if(developerChoice == 1){ // Developer Personal Info
            System.out.println("My Profile: ");
            System.out.println(loggedInEmployee.toString());
            System.out.println("Tenure: ");
            System.out.println(c.calculateEmployeeTenure(loggedInEmployee.getId()));
        }
        else{
            System.out.println("Invalid Choice!");
        }
    }
}
