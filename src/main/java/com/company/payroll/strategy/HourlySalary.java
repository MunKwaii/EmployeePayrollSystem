package com.company.payroll.strategy;

//SRP
public class HourlySalary implements SalaryCalculationStrategy {
    private double hourlyRate;
    private int hoursWorked;

    public HourlySalary(double hourlyRate, int hoursWorked) {
        if (hourlyRate < 0 || hoursWorked < 0) {
            throw new IllegalArgumentException("Đơn giá và số giờ không được âm");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public String getSalaryDescription() {
        return String.format("Bán thời gian (%d giờ)", hoursWorked);
    }
}