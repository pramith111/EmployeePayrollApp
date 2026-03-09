package com.payroll;

public class UC1_EmployeeRegistration {

    // Validate email
    static boolean isValidEmail(String email) {
        return email.matches("^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$");
    }

    // Validate phone
    static boolean isValidPhone(String phone) {
        return phone.matches("^[0-9]{10}$");
    }

    // Validate employee ID
    static boolean isValidEmployeeId(String id) {
        return id.matches("^EMP[0-9]{3}$");
    }

    // Validate salary
    static boolean isValidSalary(double salary) {
        return salary > 0;
    }

    public static void main(String[] args) {

        
        System.out.println("   UC1: Employee Registration            ");
      

        // Test data
        String employeeId = "EMP001";
        String name       = "John Smith";
        String email      = "john.smith@company.com";
        String phone      = "9876543210";
        double salary     = 50000.00;

        System.out.println("   Validating inputs...");
      

        // Validate all inputs
        if (!isValidEmployeeId(employeeId)) {
            System.out.println("   ERROR: Invalid Employee ID format!");
            System.out.println("   Expected format: EMP followed by 3 digits");
            return;
        }
        System.out.println("   Employee ID : " + employeeId + " ✓");

        if (!isValidEmail(email)) {
            System.out.println("   ERROR: Invalid Email format!");
            return;
        }
        System.out.println("   Email       : " + email + " ✓");

        if (!isValidPhone(phone)) {
            System.out.println("   ERROR: Invalid Phone format!");
            System.out.println("   Expected: 10 digit number");
            return;
        }
        System.out.println("   Phone       : " + phone + " ✓");

        if (!isValidSalary(salary)) {
            System.out.println("   ERROR: Salary must be greater than 0!");
            return;
        }
        System.out.println("   Salary      : " + salary + " ✓");

       
        System.out.println("   All validations passed!");
      

        // Create Employee object
        Employee emp = new Employee(employeeId, name, email, phone, salary);

        // Display registered employee
        System.out.println(emp);
    }
}
