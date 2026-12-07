//4. Wap in Java to accept n numbers check how many of them are even ,how many are odd and their individual sums  along
 With grand total 
import java.util.*;
public class Q4 {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();

        int evenCount = 0, oddCount = 0;
        int evenSum = 0, oddSum = 0;

        System.out.println("Enter " + n + " numbers:");

        for (int i = 1; i <= n; i++) {
            int num = sc.nextInt();

            if (num % 2 == 0) {
                evenCount++;
                evenSum += num;
            } else {
                oddCount++;
                oddSum += num;
            }
        }
        System.out.println("Number of Even Numbers = " + evenCount);
        System.out.println("Number of Odd Numbers = " + oddCount);
        System.out.println("Sum of Even Numbers = " + evenSum);
        System.out.println("Sum of Odd Numbers = " + oddSum);

        sc.close();
    }
}
