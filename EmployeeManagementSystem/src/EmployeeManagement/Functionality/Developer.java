package EmployeeManagement.Functionality;

import java.time.LocalDate;

public class Developer extends Employee{

    double transportationAllowance = 2500;
    double baseSalary;
    double netSalary;

    public Developer(String name, LocalDate joinDate,double baseSalary, int departmentID, String password) {
        super(name, joinDate, departmentID, password);
        this.setBaseSalary(baseSalary);
    }

    @Override
    public String toString() {

        return "Employee Info { ID: " + this.getId() + " Name: " + this.name + " Join Date: " +
                this.joinDate + " Base Salary: " + this.joinDate + " Net Salary: " + this.netSalary +
                " Department Name: Development";
    }

    @Override
    protected double calculateSalary() {
        return super.calculateSalary();
    }

}
