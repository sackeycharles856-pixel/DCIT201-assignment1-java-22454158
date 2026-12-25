// Charles Sackey, 22454158, Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "EMP001", 5000.0),
            new HourlyEmployee("Kofi Asare", "EMP002", 12.0, 170.0),
            new CommissionEmployee("Efua Owusu", "EMP003", 500.0, 5000.0, 0.05),
            new Intern("Kwame Mensah", "EMP004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for Ama Mensah: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));
        System.out.printf("15.0%% bonus for Ama Mensah: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 15.0));

        for (Employee employee : staff) {
            Payroll.describe(employee);
        }
    }
}
