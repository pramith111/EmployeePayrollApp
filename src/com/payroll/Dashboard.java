package com.payroll;

public interface Dashboard {

    // Every dashboard must implement these
    void displayHeader();
    void displayPayslipSummary();
    void displayYTDSummary();
    void displayMenu();
}