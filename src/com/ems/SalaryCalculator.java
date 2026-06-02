package com.ems;
public class SalaryCalculator {

    public static void calculateSalary(Employee emp) {

        double basic = emp.getBasicSalary();

        double hra = basic * 0.20;
        double da = basic * 0.10;
        double pf = basic * 0.05;

        double netSalary = basic + hra + da - pf;

        System.out.println("\n----- Salary Details -----");
        System.out.println("Employee ID : " + emp.getEmployeeId());
        System.out.println("Employee Name : " + emp.getEmployeeName());
        System.out.println("Basic Salary : " + basic);
        System.out.println("HRA : " + hra);
        System.out.println("DA : " + da);
        System.out.println("PF : " + pf);
        System.out.println("Net Salary : " + netSalary);
    }
}