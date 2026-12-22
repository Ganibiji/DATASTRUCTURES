import java.util.Scanner;

// [NOTE] The flowchart "Take input of a salary. If salary > 10000 add bonus 2000, otherwise add bonus 1000".
public class SalaryBonus {

    static int salaryWithBonus(int salary) {
        if (salary > 10000) {      // [NOTE] decision diamond
            salary = salary + 2000; // [NOTE] process box (Y branch)
        } else {
            salary = salary + 1000; // [NOTE] process box (N branch)
        }
        return salary;              // [OUT] output parallelogram
    }

    public static void main(String[] args) {
        // [NOTE] Start (oval)
        int[] samples = {8000, 10000, 10001, 25000};   // [OUT] fixed inputs so the output is predictable
        for (int s : samples) {
            System.out.println("salary " + s + " -> " + salaryWithBonus(s));
        }
        // [NOTE] To read from the keyboard instead, use:
        // [NOTE] Scanner in = new Scanner(System.in); int salary = in.nextInt();
    }
}
