package EmployeeManagement.Functionality;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

public class Company {

    public static List<Employee> employees = new ArrayList<>();
    public static List<Department> departments = new ArrayList<>();

    public static boolean confirmLogin(int employeeId, String password){

        Employee employee = sortAndFindEmployee(employeeId);
        if(employee != null){
            return employee.password.equals(password);
        }
        return false;
    }

    // Sorting Employees By Join Date
    public static List<Employee> sortEmployeesByJoinDate(){
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getJoinDate))
                .toList();
    }

    // Sorting Employees By Salary
    public static List<Employee> sortEmployeesBySalary(){
        return employees.stream()
                .sorted(Comparator.comparing(Employee::getNetSalary))
                .toList();
    }

    // Calculate Total Company Salary
    public static double calculateTotalCompanySalary(){
        return employees.stream().mapToDouble(d -> d.netSalary).sum();
    }

    // Calculate Average Salary Per Department
    public static Map<Integer, Double> calculateAverageDepartmentSalary(){

        Map<Integer, Double> salaryAverageByGroup = new HashMap<>();
        Map<Integer, List<Employee>> groupedEmployees = groupEmployeesByDepartment();
        groupedEmployees.forEach((groupId, employees) -> {

            OptionalDouble average = employees.stream()
                            .mapToDouble(Employee::getNetSalary)
                            .average();
            if(average.isPresent())
                salaryAverageByGroup.put(groupId, average.getAsDouble());
        });
        return salaryAverageByGroup;
    }

    // Group Employees By Department
    public static Map<Integer, List<Employee>> groupEmployeesByDepartment(){

        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartmentID));
    }

    // Calculate Tenure of Employee
    public int calculateEmployeeTenure(int employeeId){

        Employee employee = sortAndFindEmployee(employeeId);
        Period tenurePeriod = Period.between(employee.joinDate, LocalDate.now());

        return tenurePeriod.getYears();
    }

    // Sort And Find departments
    public static Optional<Department> sortAndFindDepartment(int departmentId) throws DepartmentNotFoundException {
        return Optional.ofNullable(departments.stream()
                .sorted(Comparator.comparing(Department::getId))
                .filter(d -> d.getId() == departmentId).findFirst()
                .orElseThrow(() -> new DepartmentNotFoundException("Department " + departmentId + " Not Found!")));
    }
    public static Employee binarySearchByEmployeeId(int id) {

        int left = 0;
        int right = employees.size() - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int midId = employees.get(mid).getId();

            if (midId == id) {
                return employees.get(mid);
            } else if (midId < id) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return null;
    }

    public static Employee sortAndFindEmployee(int employeeId){

        Comparator<Employee> comp = Comparator.comparingInt(Employee::getId);
        Collections.sort(employees, comp);
        return binarySearchByEmployeeId(employeeId);
    }

    public static void viewEmployee(int employeeId){
        Employee employee = Company.sortAndFindEmployee(employeeId);
        System.out.println("Employee Info { ID: " + employee.getId() + " Name: " + employee.name + " Join Date: " +
                employee.joinDate + " Base Salary: " + employee.baseSalary + " Net Salary: " + employee.netSalary +
                " Department ID: " + employee.departmentID);
    }

    public static void viewAllEmployees(){
        new ArrayList<>(employees).stream().map(Employee::getId).forEach(Company::viewEmployee);
    }
}
