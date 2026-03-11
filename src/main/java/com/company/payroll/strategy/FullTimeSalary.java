package com.company.payroll.strategy;

//SRP
public class FullTimeSalary implements SalaryCalculationStrategy {
    private double baseSalary;

    public FullTimeSalary(double baseSalary) {
        if (baseSalary < 0) throw new IllegalArgumentException("Lương không được âm");
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }

    @Override
    public String getSalaryDescription() {
        return "Toàn thời gian (Lương cứng)";
    }
}