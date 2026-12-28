// Name: Midodzi Emmanuel Mawuli
// Student ID: 22465369
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Efua Owusu", "EMP-01", 4500.0),
            new HourlyEmployee("Yaw Mensah", "EMP-02", 25.0, 170.0),
            new CommissionEmployee("Abena Asante", "EMP-03", 2000.0, 15000.0, 0.10),
            new Intern("Kofi Darko", "INT-01")
        };

        System.out.println("--- Staff List ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default Bonus (10%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom Bonus (15%%) for %s: GHS %.2f%n",
                staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\n--- Descriptions ---");
        for (Employee e : staff) {
            Payroll.describe(e);
        }
    }
}