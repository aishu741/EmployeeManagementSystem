package com.ems;
import java.util.ArrayList;

public class EmployeeService {

    private ArrayList<Employee> employeeList = new ArrayList<>();

    // Add Employee
    public void addEmployee(Employee emp) {
        employeeList.add(emp);
        System.out.println("Employee Added Successfully.");
    }

    // View Employees
    public void viewEmployees() {

        if(employeeList.isEmpty()) {
            System.out.println("No Employee Records Found.");
            return;
        }

        System.out.println("\n---------------------------------------------------------------");
        System.out.printf("%-5s %-15s %-15s %-15s %-10s\n",
                "ID","Name","Department","Designation","Salary");
        System.out.println("---------------------------------------------------------------");

        for(Employee emp : employeeList) {
            System.out.printf("%-5d %-15s %-15s %-15s %-10.2f\n",
                    emp.getEmployeeId(),
                    emp.getEmployeeName(),
                    emp.getDepartment(),
                    emp.getDesignation(),
                    emp.getBasicSalary());
        }
    }

    // Search Employee
    public Employee searchEmployee(int id) {

        for(Employee emp : employeeList) {
            if(emp.getEmployeeId() == id) {
                return emp;
            }
        }

        return null;
    }

    // Delete Employee
    public boolean deleteEmployee(int id) {

        Employee emp = searchEmployee(id);

        if(emp != null) {
            employeeList.remove(emp);
            return true;
        }

        return false;
    }

    // Update Employee
    public boolean updateEmployee(int id, String name,
                                  String department,
                                  String designation,
                                  double salary) {

        Employee emp = searchEmployee(id);

        if(emp != null) {
            emp.setEmployeeName(name);
            emp.setDepartment(department);
            emp.setDesignation(designation);
            emp.setBasicSalary(salary);
            return true;
        }

        return false;
    }
}