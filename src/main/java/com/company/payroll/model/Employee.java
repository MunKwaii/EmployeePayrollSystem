package com.company.payroll.model;
import com.company.payroll.strategy.SalaryCalculationStrategy;

//SRP
//DIP
public class Employee {
    private String name;
    private String role;
    private SalaryCalculationStrategy salaryStrategy;

    public Employee(String name, String role, SalaryCalculationStrategy salaryStrategy) {
        this.name = name;
        this.role = role;
        this.salaryStrategy = salaryStrategy;
    }

    // LSP: Gọi hàm trừu tượng tính lương
    public double getFinalSalary() {
        return salaryStrategy.calculateSalary();
    }

    public String getName() { return name; }
    public String getRole() { return role; }
    public SalaryCalculationStrategy getSalaryStrategy() { return salaryStrategy; }
}