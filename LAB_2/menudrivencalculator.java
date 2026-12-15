import java.util.Scanner;
public class calculation1
{
    int num1;
    int num2;
    int num3;

    static int choice = 0;

    Scanner sc = new Scanner(System.in);

    public void menu()
    {
        System.out.println("1 = addition of two numbers");
        System.out.println("2 = subtraction of two numbers");
        System.out.println("3 = multiplication of two numbers");
        System.out.println("4 = division of two numbers");
        System.out.println("5 = Exit");
    }

    public void addition()
    {
        System.out.println("Enter the first number");
        num1 = sc.nextInt();

        System.out.println("Enter the second number");
        num2 = sc.nextInt();

        num3 = num1 + num2;

        System.out.println("Addition = " + num3);
    }

    public void substration()
    {
        System.out.println("Enter the first number");
        num1 = sc.nextInt();

        System.out.println("Enter the second number");
        num2 = sc.nextInt();

        num3 = num1 - num2;

        System.out.println("Subtraction = " + num3);
    }

    public void multiplication()
    {
        System.out.println("Enter the first number");
        num1 = sc.nextInt();

        System.out.println("Enter the second number");
        num2 = sc.nextInt();

        num3 = num1 * num2;

        System.out.println("Multiplication = " + num3);
    }

    public void division()
    {
        System.out.println("Enter the first number");
        num1 = sc.nextInt();

        System.out.println("Enter the second number");
        num2 = sc.nextInt();

        if (num2 != 0)
        {
            num3 = num1 / num2;
            System.out.println("Division = " + num3);
        }
        else
        {
            System.out.println("Division by zero is not possible");
        }
    }

    public static void main(String args[])
    {
        int x = 1;

        calculation1 C = new calculation1();

        while (x == 1)
        {
            C.menu();

            System.out.println("Enter Your Choice");
            choice = C.sc.nextInt();

            switch(choice)
            {
                case 1:
                    C.addition();
                    break;

                case 2:
                    C.substration();
                    break;

                case 3:
                    C.multiplication();
                    break;

                case 4:
                    C.division();
                    break;

                case 5:
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

            System.out.println("Do you want to continue press (y=1/n=0)");
            x = C.sc.nextInt();
        }

        C.sc.close();
    }
}
