package com.company.payroll;
import com.company.payroll.model.Employee;
import com.company.payroll.output.ConsolePayslipPrinter;
import com.company.payroll.output.PayslipPrinter;
import com.company.payroll.service.PayrollCalculator;
import com.company.payroll.strategy.FullTimeSalary;
import com.company.payroll.strategy.HourlySalary;
import com.company.payroll.strategy.SalaryCalculationStrategy;
import java.util.List;

public class PayrollApp {
    public static void main(String[] args) {
        System.out.println("--- KHỞI ĐỘNG HỆ THỐNG TÍNH LƯƠNG (SOLID DEMO) ---\n");
        PayrollCalculator calculator = new PayrollCalculator();
        PayslipPrinter printer = new ConsolePayslipPrinter();
        SalaryCalculationStrategy devSalary = new FullTimeSalary(20000000);
        SalaryCalculationStrategy testerSalary = new FullTimeSalary(15000000);
        SalaryCalculationStrategy parttimeSalary = new HourlySalary(50000, 120);
        Employee emp1 = new Employee("Nguyễn Văn A", "Backend Dev", devSalary);
        Employee emp2 = new Employee("Trần Thị B", "QA/Tester", testerSalary);
        Employee emp3 = new Employee("Lê Văn C", "Cộng tác viên", parttimeSalary);
        List<Employee> companyEmployees = List.of(emp1, emp2, emp3);
        double totalPayroll = calculator.calculateTotalPayroll(companyEmployees);
        printer.printPayslip(companyEmployees, totalPayroll);
    }
}