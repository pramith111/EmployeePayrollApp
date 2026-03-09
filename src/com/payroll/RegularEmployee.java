package com.payroll;

public class RegularEmployee extends User {

    private String employeeId;

    // Constructor
    public RegularEmployee(String username, String password, String employeeId) {
        super(username, password, "EMPLOYEE");
        this.employeeId = employeeId;
    }

    // Polymorphism - override authenticate
    @Override
    public boolean authenticate(String inputPassword) {
        return getPassword().equals(inputPassword);
    }

    // Override showDashboard
    @Override
    public void showDashboard() {
       
        System.out.println("   Employee Dashboard                    ");
      
        System.out.println("   Welcome  : " + getUsername());
        System.out.println("   Role     : " + getRole());
        System.out.println("   Emp ID   : " + employeeId);
      
        System.out.println("   > View Payslip                        ");
        System.out.println("   > Download Payslip                    ");
        System.out.println("   > View Profile                        ");
        
    }
}