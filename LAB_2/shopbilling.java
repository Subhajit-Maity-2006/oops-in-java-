import java.util.Scanner;

class ToyCollection
{
    public static double totalAmount;

    public double indAmount;
    public String ToyId;
    public String ToyName;
    public double Price;
    public int Qty;

    Scanner sc = new Scanner(System.in);

    public void acceptData()
    {
        System.out.println("Enter Id of the Toy:");
        ToyId = sc.nextLine();

        System.out.println("Enter Name of the Toy:");
        ToyName = sc.nextLine();

        System.out.println("Enter Price of the Toy:");
        Price = sc.nextDouble();

        System.out.println("Enter Quantity of the Toy:");
        Qty = sc.nextInt();

        indAmount = Price * Qty;
        totalAmount = totalAmount + indAmount;

        sc.nextLine();
    }

    public void display()
    {
        System.out.println("\nToy ID: " + ToyId);
        System.out.println("Toy Name: " + ToyName);
        System.out.println("Price: " + Price);
        System.out.println("Quantity: " + Qty);
        System.out.println("Individual Amount: " + indAmount);
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Number of Toys:");
        int n = sc.nextInt();

        ToyCollection t[] = new ToyCollection[n];

        for(int i = 0; i < n; i++)
        {
            t[i] = new ToyCollection();
            t[i].acceptData();
        }

        System.out.println("\n----- TOY DETAILS -----");

        for(int i = 0; i < n; i++)
        {
            t[i].display();
        }

        System.out.println("\nTotal Collection Amount: "
                           + totalAmount);

        sc.close();
    }
}
