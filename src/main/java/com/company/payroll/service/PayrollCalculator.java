package com.company.payroll.service;
import com.company.payroll.model.Employee;
import java.util.List;

//SRP
public class PayrollCalculator {
    //OCP & LSP
    public double calculateTotalPayroll(List<Employee> employees) {
        double total = 0;
        for (Employee emp : employees) {
            total += emp.getFinalSalary();
        }
        return total;
    }
}