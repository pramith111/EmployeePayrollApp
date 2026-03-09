package com.payroll;

public class Manager extends User {

    private String department;

    // Constructor
    public Manager(String username, String password, String department) {
        super(username, password, "MANAGER");
        this.department = department;
    }

    // Polymorphism - override authenticate
    @Override
    public boolean authenticate(String inputPassword) {
        return getPassword().equals(inputPassword);
    }

    // Override showDashboard
    @Override
    public void showDashboard() {
     
        System.out.println("   Manager Dashboard                     ");
       
        System.out.println("   Welcome    : " + getUsername());
        System.out.println("   Role       : " + getRole());
        System.out.println("   Department : " + department);
       
        System.out.println("   > View All Employees                  ");
        System.out.println("   > Generate Payroll                    ");
        System.out.println("   > View Reports                        ");
        System.out.println("   > Manage Team                         ");
        
    }
}