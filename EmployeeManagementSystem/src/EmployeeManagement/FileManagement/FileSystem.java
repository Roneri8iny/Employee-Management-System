package EmployeeManagement.FileManagement;

import EmployeeManagement.Functionality.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

public class FileSystem {

    public static void saveEmployees(String fileName) {

        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(fileName), StandardCharsets.UTF_8)) {

            for (Employee e : Company.employees) {

                String type = "";
                if(e instanceof Manager)
                    type = "Manager";
                else if (e instanceof HR) {
                    type = "HR";
                } else if (e instanceof Developer) {
                    type = "Developer";
                }
                writer.write(
                        e.getId() + "," +
                        e.getName() + "," +
                        e.getJoinDate() + "," +
                        e.getDepartmentID() + "," +
                        e.getBaseSalary() + "," +
                        e.getPassword() + "," +
                        type
                );
                writer.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveDepartments(String fileName) {

        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(fileName), StandardCharsets.UTF_8)) {

            for (Department d : Company.departments) {
                writer.write(d.getId() + "," + d.getName());
                writer.newLine();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveProjects(String fileName) {

        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(fileName), StandardCharsets.UTF_8)) {

            for (Department d : Company.departments) {
                for (Project p : d.projects) {
                    writer.write(p.getId() + "," + p.getName() + "," + d.getId());
                    writer.newLine();
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveTasks(String fileName) {

        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(fileName), StandardCharsets.UTF_8)) {

            for (Department d : Company.departments) {
                for (Project p : d.projects) {
                    for (Task t : p.tasks) {
                        writer.write(
                                t.getId() + "," +
                                    t.getTitle() + "," +
                                    t.getStatus() + "," +
                                    p.getId()
                        );
                        writer.newLine();
                    }
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void loadDepartments(String file) throws IOException {

        Company.departments.clear();
        int maxId = 0;

        try (BufferedReader r = Files.newBufferedReader(Path.of(file), StandardCharsets.UTF_8)) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] departmentInfo = line.split(",");

                Department department = new Department(departmentInfo[1]);
                department.setId(Integer.parseInt(departmentInfo[0]));

                maxId = Math.max(maxId, department.getId());
                Company.departments.add(department);
            }
        }

        Department.resetNextId(maxId + 1);
    }

    public static void loadEmployees(String file) throws IOException {

        Company.employees.clear();
        int maxId = 0;

        try (BufferedReader r = Files.newBufferedReader(Path.of(file), StandardCharsets.UTF_8)) {
            String line;
            while ((line = r.readLine()) != null) {

                String[] employeeInfo = line.split(",");

                Employee e = null;
                if (employeeInfo[6].equals("Manager")) {
                    e = new Manager(employeeInfo[1], LocalDate.parse(employeeInfo[2]),
                            Double.parseDouble(employeeInfo[4]),
                            Integer.parseInt(employeeInfo[3]), employeeInfo[5]);
                } else if(employeeInfo[6].equals("HR")) {
                    e = new HR(employeeInfo[1], LocalDate.parse(employeeInfo[2]),
                            Double.parseDouble(employeeInfo[4]),
                            Integer.parseInt(employeeInfo[3]), employeeInfo[5]);
                }else if(employeeInfo[6].equals("Developer")) {
                    e = new Developer(employeeInfo[1], LocalDate.parse(employeeInfo[2]),
                            Double.parseDouble(employeeInfo[4]),
                            Integer.parseInt(employeeInfo[3]), employeeInfo[5]);
                }

                assert e != null;
                e.setId(Integer.parseInt(employeeInfo[0]));

                maxId = Math.max(maxId, e.getId());

                Company.employees.add(e);
            }
        }

        Employee.resetNextId(maxId + 1);
    }

    public static void loadProjects(String file) throws IOException {

        int maxId = 0;

        try (BufferedReader r = Files.newBufferedReader(Path.of(file), StandardCharsets.UTF_8)) {
            String line;
            while ((line = r.readLine()) != null) {

                String[] projectInfo = line.split(",");

                Project project = new Project(projectInfo[1]);
                project.setId(Integer.parseInt(projectInfo[0]));
                maxId = Math.max(maxId, project.getId());

                int deptId = Integer.parseInt(projectInfo[2]);

                Company.departments.stream()
                        .filter(d -> d.getId() == deptId)
                        .findFirst()
                        .ifPresent(d -> d.projects.add(project));
            }
        }

        Project.resetNextId(maxId + 1);
    }

    public static void loadTasks(String file) throws IOException {

        int maxId = 0;

        try (BufferedReader r = Files.newBufferedReader(Path.of(file), StandardCharsets.UTF_8)) {
            String line;
            while ((line = r.readLine()) != null) {

                String[] taskInfo = line.split(",");

                Task task = new Task(taskInfo[1], TaskStatus.valueOf(taskInfo[2]));
                task.setId(Integer.parseInt(taskInfo[0]));
                maxId = Math.max(maxId, task.getId());

                int projectId = Integer.parseInt(taskInfo[3]);

                for (Department d : Company.departments) {
                    for (Project pr : d.projects) {
                        if (pr.getId() == projectId) {
                            pr.tasks.add(task);
                        }
                    }
                }
            }
        }

        Task.resetNextId(maxId + 1);
    }

    public static void linkEmployeesToDepartments() {

        for (Employee e : Company.employees) {
            Company.departments.stream()
                    .filter(d -> d.getId() == e.getDepartmentID())
                    .findFirst()
                    .ifPresent(d -> d.employees.add(e));
        }
    }

}
