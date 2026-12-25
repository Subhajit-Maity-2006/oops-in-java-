import java.util.Scanner;

class Customer {
    String name;
    String cell;
    String pkg;
    int age;

    void getData(Scanner sc) {
        System.out.print("Enter Customer Name: ");
        name = sc.nextLine();

        System.out.print("Enter Customer Cell: ");
        cell = sc.nextLine();

        System.out.print("Enter Customer Package: ");
        pkg = sc.nextLine();

        System.out.print("Enter Customer Age: ");
        age = sc.nextInt();
        sc.nextLine();
    }

    void display() {
        System.out.println("Customer Name: " + name);
        System.out.println("Customer Cell: " + cell);
        System.out.println("Customer Package: " + pkg);
        System.out.println("Customer Age: " + age);
        System.out.println("----------------------");
    }
}

class CustomerDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Customer c[] = new Customer[3];

        // Accept customer details
        for (int i = 0; i < 3; i++) {
            c[i] = new Customer();

            System.out.println("\nEnter Details of Customer " + (i + 1));
            c[i].getData(sc);
        }

        // Display customer details
        System.out.println("\nCustomer Details:");

        for (int i = 0; i < 3; i++) {
            c[i].display();
        }

        sc.close();
    }
}
