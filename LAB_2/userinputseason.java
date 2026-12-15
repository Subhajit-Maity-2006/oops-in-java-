import java.util.Scanner;

class Q4
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the month number (1-12):");
        int month = sc.nextInt();

        String season;

        if(month == 12 || month == 1 || month == 2)
            season = "Winter";

        else if(month == 3 || month == 4 || month == 5)
            season = "Spring";

        else if(month == 6 || month == 7 || month == 8)
            season = "Summer";

        else if(month == 9 || month == 10 || month == 11)
            season = "Autumn";

        else
            season = "Bogus Month and you are not entering right value";

        System.out.println("A " + season + " season");

        sc.close();
    }
}
