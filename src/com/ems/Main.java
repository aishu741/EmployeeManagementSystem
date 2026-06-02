package com.ems;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        int choice;

        do {

            System.out.println("\n===== Employee Management System =====");

            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Calculate Salary");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Employee Name: ");
                    String name = sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Designation: ");
                    String desig = sc.nextLine();

                    System.out.print("Basic Salary: ");
                    double salary = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Mobile Number: ");
                    String mobile = sc.nextLine();

                    Employee emp = new Employee(
                            id, name, dept, desig,
                            salary, email, mobile);

                    service.addEmployee(emp);

                    break;

                case 2:
                    service.viewEmployees();
                    break;

                case 3:

                    System.out.print("Enter Employee ID: ");
                    int searchId = sc.nextInt();

                    Employee found = service.searchEmployee(searchId);

                    if(found != null) {
                        System.out.println("Employee Found");
                        System.out.println("Name: " +
                                found.getEmployeeName());
                    } else {
                        System.out.println("Employee Not Found");
                    }

                    break;

                case 4:

                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("New Department: ");
                    String newDept = sc.nextLine();

                    System.out.print("New Designation: ");
                    String newDesig = sc.nextLine();

                    System.out.print("New Salary: ");
                    double newSalary = sc.nextDouble();

                    boolean updated =
                            service.updateEmployee(
                                    updateId,
                                    newName,
                                    newDept,
                                    newDesig,
                                    newSalary);

                    if(updated)
                        System.out.println("Updated Successfully");
                    else
                        System.out.println("Employee Not Found");

                    break;

                case 5:

                    System.out.print("Enter Employee ID: ");
                    int deleteId = sc.nextInt();

                    boolean deleted =
                            service.deleteEmployee(deleteId);

                    if(deleted)
                        System.out.println("Deleted Successfully");
                    else
                        System.out.println("Employee Not Found");

                    break;

                case 6:

                    System.out.print("Enter Employee ID: ");
                    int salaryId = sc.nextInt();

                    Employee salaryEmp =
                            service.searchEmployee(salaryId);

                    if(salaryEmp != null)
                        SalaryCalculator.calculateSalary(salaryEmp);
                    else
                        System.out.println("Employee Not Found");

                    break;

                case 7:
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 7);

        sc.close();
    }
}