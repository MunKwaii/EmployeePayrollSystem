package com.company.payroll.strategy;

//ISP
public interface SalaryCalculationStrategy {
    double calculateSalary();
    String getSalaryDescription();
}