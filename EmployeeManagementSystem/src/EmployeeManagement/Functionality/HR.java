package EmployeeManagement.Functionality;

import java.time.LocalDate;
import java.util.Optional;

public class HR extends Employee{

    double transportationAllowance = 1000;
    double baseSalary;
    double netSalary;

    public HR(String name, LocalDate joinDate, double baseSalary, int departmentID, String password) {
        super(name, joinDate, departmentID, password);
        this.setBaseSalary(baseSalary);
    }

    // Add New Employees
    public void addNewEmployee(Employee employee) throws Exception {
        try {
            employee.netSalary = employee.calculateSalary();
            addEmployeeToDepartment(employee, employee.departmentID);
            Company.employees.add(employee);
            System.out.print("Employee Added Successfully!");
        }catch(DepartmentNotFoundException e){
            System.out.println(e.getMessage());
        }
    }

    // Update Base Salary
    public void updateBaseSalary(int employeeId, double newBaseSalary) throws Exception {

        Employee employee = Company.sortAndFindEmployee(employeeId);
        if(employee != null) {
            employee.baseSalary = newBaseSalary;
            //employee.netSalary = employee.calculateSalary();
            employee.setBaseSalary(employee.calculateSalary());
            System.out.print("Base Salary Updated Successfully!");
        }
        else
            throw new Exception("Employee Not Found!");
    }

    // Delete Employee
    public void deleteEmployee(int employeeId) throws Exception {

        Employee employee = Company.sortAndFindEmployee(employeeId);
        if(employee != null){
            Company.employees.remove(employee);
            System.out.print("Employee Deleted Successfully!");
        }
        else
            throw new Exception("Employee Not Found!");
    }

    // Add Employee to Department
    public void addEmployeeToDepartment(Employee employee, int departmentID) throws Exception {

        //Employee employee = Company.sortAndFindProject(employeeId);
        if(employee != null){
            try {
                Optional<Department> department = Company.sortAndFindDepartment(departmentID);
                department.ifPresent(dept -> dept.employees.add(employee));
            }catch(DepartmentNotFoundException e){
                System.out.println(e.getMessage());
            }
        }
        else
            throw new Exception("Employee Not Found!");
    }

//    @Override
//    public String toString() {
//
//        return "Employee Info { ID: " + this.getId() + " Name: " + this.name + " Join Date: " +
//                 this.joinDate + " Base Salary: " + this.joinDate + " Net Salary: " + this.netSalary +
//                " Department Name: Human Resources";
//    }


    @Override
    protected double calculateSalary() {
        return super.calculateSalary();
    }
}
