package com.payroll;

public class Payslip {

    // Composition - Payslip HAS-A Employee
    // Composition - Payslip HAS-A SalaryComponents
    private Employee          employee;
    private SalaryComponents  salaryComponents;
    private String            month;
    private String            year;

    // Constructor
    public Payslip(Employee employee, String month, String year) {
        this.employee         = employee;
        this.month            = month;
        this.year             = year;
        this.salaryComponents = new SalaryComponents(employee.getBasicSalary());
    }

    // Getters
    public Employee         getEmployee()         { return employee; }
    public SalaryComponents getSalaryComponents() { return salaryComponents; }
    public String           getMonth()            { return month; }
    public String           getYear()             { return year; }

    // toString - format payslip
    @Override
    public String toString() {
        SalaryComponents sc = salaryComponents;
        return  "==========================================\n" +
                "         EMPLOYEE PAYSLIP                \n" +
                "==========================================\n" +
                "   Employee ID  : " + employee.getEmployeeId() + "\n" +
                "   Name         : " + employee.getName()       + "\n" +
                "   Month        : " + month + " " + year       + "\n" +
                "------------------------------------------\n" +
                "   EARNINGS                              \n" +
                "------------------------------------------\n" +
                "   Basic Salary      : " + sc.getBasicSalary()      + "\n" +
                "   HRA (40%)         : " + sc.getHra()              + "\n" +
                "   Travel Allowance  : " + sc.getTravelAllowance()  + "\n" +
                "   Medical Allowance : " + sc.getMedicalAllowance() + "\n" +
                "------------------------------------------\n" +
                "   Gross Salary      : " + sc.getGrossSalary()      + "\n" +
                "------------------------------------------\n" +
                "   DEDUCTIONS                            \n" +
                "------------------------------------------\n" +
                "   PF  Deduction(12%): " + sc.getPfDeduction()      + "\n" +
                "   Tax Deduction(10%): " + sc.getTaxDeduction()      + "\n" +
                "------------------------------------------\n" +
                "   Total Deductions  : " + sc.getTotalDeductions()   + "\n" +
                "==========================================\n" +
                "   NET SALARY        : " + sc.getNetSalary()         + "\n" +
                "==========================================";
    }
}