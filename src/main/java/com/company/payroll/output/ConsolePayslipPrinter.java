package com.company.payroll.output;
import com.company.payroll.model.Employee;
import java.util.List;

//SRP
public class ConsolePayslipPrinter implements PayslipPrinter {
    @Override
    public void printPayslip(List<Employee> employees, double totalPayroll) {
        System.out.println("\n===== BẢNG LƯƠNG THÁNG =====");
        System.out.printf("%-20s | %-15s | %-25s | %-15s\n",
                "Tên nhân viên", "Vị trí", "Chính sách", "Lương thực nhận");
        System.out.println("---------------------------------------------------------------------------------");

        for (Employee emp : employees) {
            System.out.printf("%-20s | %-15s | %-25s | %,.0f VNĐ\n",
                    emp.getName(), emp.getRole(),
                    emp.getSalaryStrategy().getSalaryDescription(),
                    emp.getFinalSalary());
        }

        System.out.println("---------------------------------------------------------------------------------");
        System.out.printf("TỔNG QUỸ LƯƠNG CÔNG TY: %,.0f VNĐ\n", totalPayroll);
        System.out.println("============================");
    }
}