package EmployeeManagement.Functionality;

import java.time.LocalDate;

public class Employee {

    private int id;
    protected String name;
    protected LocalDate joinDate;
    static private int nextId = 1;
    int departmentID;
    double baseSalary;
    double transportationAllowance;
    double netSalary;
    final double deductionPercentage = 10;
    String password;
    //protected int paidLeaveDays;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getDepartmentID() {
        return departmentID;
    }

    public Employee(String name, LocalDate joinDate, int departmentID, String password) {
        this.name = name;
        this.joinDate = joinDate;
        this.departmentID = departmentID;
        this.password = password;
        this.id = nextId;
        nextId++;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    protected double calculateSalary(){
        double grossSalary = transportationAllowance + baseSalary;
        netSalary = grossSalary - (deductionPercentage/ 100 * baseSalary);
        return netSalary;
    };

    public double getNetSalary() {
        return netSalary;
    }

    @Override
    public String toString() {

        return "Employee Info { ID: " + this.getId() + " Name: " + this.name + " Join Date: " +
                 this.joinDate + " Base Salary: " + this.joinDate + " Net Salary: " + this.netSalary +
                " Department ID: " + this.departmentID;
    }

    public void employeePublicInfo(){
        System.out.println("Employee ID: " + this.id + " Employee Name: " + this.name);
    }

    public static void resetNextId(int value) {
        nextId = value;
    }
}
