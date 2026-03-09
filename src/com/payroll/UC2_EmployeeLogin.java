package com.payroll;

public class UC2_EmployeeLogin {

    // Max login attempts allowed
    static final int MAX_ATTEMPTS = 3;

    static void login(User user, String inputPassword) {

        
        System.out.println("   UC2: Employee Login                   ");
       
        System.out.println("   Username : " + user.getUsername());
        System.out.println("   Role     : " + user.getRole());
       
        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < MAX_ATTEMPTS) {
            attempts++;
            System.out.println("   Login attempt " + attempts + " of " + MAX_ATTEMPTS);

            if (user.authenticate(inputPassword)) {
                loggedIn = true;
                break;
            } else {
                System.out.println("   ERROR: Incorrect password!");
            }
        }

      

        if (loggedIn) {
            System.out.println("   Login SUCCESS!");
            
            user.showDashboard();
        } else {
            System.out.println("   ERROR: Account locked after " + MAX_ATTEMPTS + " failed attempts!");
            
        }
    }

    public static void main(String[] args) {

        // Test 1: Regular Employee - correct password
        RegularEmployee emp = new RegularEmployee("john.smith", "pass1234", "EMP001");
        login(emp, "pass1234");

        System.out.println();

        // Test 2: Manager - correct password
        Manager mgr = new Manager("sarah.jones", "mgr5678", "Engineering");
        login(mgr, "mgr5678");

        System.out.println();

        // Test 3: Wrong password - account lock
        RegularEmployee emp2 = new RegularEmployee("mike.brown", "secret99", "EMP002");
        login(emp2, "wrongpass");
    }
}

