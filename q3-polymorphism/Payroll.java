// Charles Sackey, 22454158, Question 3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee employee : staff) {
            total += employee.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent / 100.0;
    }

    public static void describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourly) {
            System.out.printf("%s worked %.0f hours.%n",
                    employee.getStaffId(), hourly.getHoursWorked());
        } else if (employee instanceof CommissionEmployee commission) {
            System.out.printf("%s sold GHS %.2f; their commission role has a fixed base plus sales commission.%n",
                    employee.getStaffId(), commission.getSalesTotal());
        } else {
            System.out.println(employee.getStaffId() + " is on a fixed amount.");
        }
    }
}
