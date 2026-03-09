package com.payroll;

public class UC5_DashboardDisplay {

    // Display any dashboard using interface
    static void showDashboard(Dashboard dashboard) {
        dashboard.displayHeader();
        dashboard.displayPayslipSummary();
        dashboard.displayYTDSummary();
        dashboard.displayMenu();
    }

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   UC5: Dashboard Display                ");
        System.out.println("==========================================");

        // --- Employee Dashboard ---
        Employee emp = new Employee(
            "EMP001", "John Smith",
            "john.smith@company.com",
            "9876543210", 50000.00
        );

        // Create 3 recent payslips
        Payslip[] recentPayslips = {
            new Payslip(emp, "March",    "2026"),
            new Payslip(emp, "February", "2026"),
            new Payslip(emp, "January",  "2026")
        };

        EmployeeDashboard empDashboard =
            new EmployeeDashboard(emp, recentPayslips);

        showDashboard(empDashboard);

        System.out.println();

        // --- Manager Dashboard ---
        Manager mgr = new Manager("sarah.jones", "mgr5678", "Engineering");

        Employee[] teamMembers = {
            new Employee("EMP001", "John Smith",  "j@c.com", "9876543210", 50000),
            new Employee("EMP002", "Mike Brown",  "m@c.com", "9876543211", 60000),
            new Employee("EMP003", "Lisa White",  "l@c.com", "9876543212", 55000)
        };

        ManagerDashboard mgrDashboard =
            new ManagerDashboard(mgr, teamMembers);

        showDashboard(mgrDashboard);
    }
}
                
