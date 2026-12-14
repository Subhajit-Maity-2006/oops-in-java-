import java.util.Scanner;

public class Greatest2
{
    int num1, num2, num3;

    Scanner sc = new Scanner(System.in);

    public void displayData()
    {
        System.out.println("Enter the first Number");
        num1 = sc.nextInt();

        System.out.println("Enter the second Number");
        num2 = sc.nextInt();

        System.out.println("Enter the third Number");
        num3 = sc.nextInt();

        if (num1 > num2 && num1 > num3)
        {
            System.out.println("First number i.e. " + num1 +
                               " is the Greatest Number");
        }
        else if (num2 > num1 && num2 > num3)
        {
            System.out.println("Second number i.e. " + num2 +
                               " is the Greatest Number");
        }
        else if (num3 > num1 && num3 > num2)
        {
            System.out.println("Third number i.e. " + num3 +
                               " is the Greatest Number");
        }
        else if (num1 == num2 && num2 == num3)
        {
            System.out.println("All the three numbers are equal");
        }
        else
        {
            System.out.println("Two numbers are equal and are the greatest");
        }
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        char x = 'y';

        while (x == 'y' || x == 'Y')
        {
            Greatest2 G2 = new Greatest2();
            G2.displayData();

            System.out.println("Do you want to continue press (y/n)");
            x = sc.next().charAt(0);
        }
    }
}
