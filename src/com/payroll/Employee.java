package com.payroll;

public class Employee {

    // Private fields - Encapsulation
    private String employeeId;
    private String name;
    private String email;
    private String phone;
    private double basicSalary;

    // Constructor
    public Employee(String employeeId, String name, String email, 
                    String phone, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.basicSalary = basicSalary;
    }

    // Getters
    public String getEmployeeId() { return employeeId; }
    public String getName()       { return name; }
    public String getEmail()      { return email; }
    public String getPhone()      { return phone; }
    public double getBasicSalary(){ return basicSalary; }

    // toString
    @Override
    public String toString() {
        return "==========================================\n" +
               "   Employee Registration Confirmed!      \n" +
               "==========================================\n" +
               "   Employee ID  : " + employeeId + "\n" +
               "   Name         : " + name       + "\n" +
               "   Email        : " + email      + "\n" +
               "   Phone        : " + phone      + "\n" +
               "   Basic Salary : " + basicSalary + "\n" +
               "==========================================";
    }
}