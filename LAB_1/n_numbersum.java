import java.util.Scanner;
public class FirstClass1 {

    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter the value of n: ");
            int n = sc.nextInt();

            int sum = 0;

            System.out.println("Enter " + n + " numbers:");

            for (int i = 1; i <= n; i++) {
                int num = sc.nextInt();
                sum = sum + num;
            }

            System.out.println("Sum = " + sum);

            sc.close();
        }
    }
