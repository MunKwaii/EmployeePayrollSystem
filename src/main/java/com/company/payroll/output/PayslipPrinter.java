package com.company.payroll.output;
import com.company.payroll.model.Employee;
import java.util.List;

//ISP
public interface PayslipPrinter {
    void printPayslip(List<Employee> employees, double totalPayroll);
}