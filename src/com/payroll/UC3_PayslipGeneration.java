package com.payroll;

public class UC3_PayslipGeneration {

    public static void main(String[] args) {

       
        System.out.println("   UC3: Payslip Generation               ");
      

        // Create Employee
        Employee emp = new Employee(
            "EMP001",
            "John Smith",
            "john.smith@company.com",
            "9876543210",
            50000.00
        );

        System.out.println("   Generating payslip for: " + emp.getName());
      

        // Generate Payslip
        Payslip payslip = new Payslip(emp, "March", "2026");

        // Display Payslip
        System.out.println(payslip);
    }
}
