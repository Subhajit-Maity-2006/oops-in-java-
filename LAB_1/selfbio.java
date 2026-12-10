
 import java.util.*;
public class Q5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();

        System.out.print("Enter Gender: ");
        char gender = sc.next().charAt(0);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Hobbies: ");
        String hobbies = sc.nextLine();

        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Subject: " + subject);
        System.out.println("Gender: " + gender);
        System.out.println("Age: " + age);
        System.out.println("Hobbies: " + hobbies);
            }
        }
