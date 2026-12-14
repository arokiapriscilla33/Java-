import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your employee ID: ");
        int employeeId = sc.nextInt();

        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);

        sc.close();
    }
}
