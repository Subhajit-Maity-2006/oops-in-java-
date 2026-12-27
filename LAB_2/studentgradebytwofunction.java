
import java.io.*;

class Student
{
    int m1, m2, m3;

    void acceptDetails() throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter marks of Subject 1: ");
        m1 = Integer.parseInt(br.readLine());

        System.out.print("Enter marks of Subject 2: ");
        m2 = Integer.parseInt(br.readLine());

        System.out.print("Enter marks of Subject 3: ");
        m3 = Integer.parseInt(br.readLine());
    }

    void displayDetails()
    {
        System.out.println("\n----- Student Grades -----");

        if(m1 >= 90 && m1 <= 100)
            System.out.println("Subject 1 Grade: O");
        else if(m1 >= 80 && m1 < 90)
            System.out.println("Subject 1 Grade: E");
        else if(m1 >= 70 && m1 < 80)
            System.out.println("Subject 1 Grade: A");
        else if(m1 >= 60 && m1 < 70)
            System.out.println("Subject 1 Grade: B");
        else if(m1 >= 50 && m1 < 60)
            System.out.println("Subject 1 Grade: C");
        else if(m1 >= 0 && m1 < 50)
            System.out.println("Subject 1 Grade: F");
        else
            System.out.println("Subject 1: Invalid Marks");


        if(m2 >= 90 && m2 <= 100)
            System.out.println("Subject 2 Grade: O");
        else if(m2 >= 80 && m2 < 90)
            System.out.println("Subject 2 Grade: E");
        else if(m2 >= 70 && m2 < 80)
            System.out.println("Subject 2 Grade: A");
        else if(m2 >= 60 && m2 < 70)
            System.out.println("Subject 2 Grade: B");
        else if(m2 >= 50 && m2 < 60)
            System.out.println("Subject 2 Grade: C");
        else if(m2 >= 0 && m2 < 50)
            System.out.println("Subject 2 Grade: F");
        else
            System.out.println("Subject 2: Invalid Marks");


        if(m3 >= 90 && m3 <= 100)
            System.out.println("Subject 3 Grade: O");
        else if(m3 >= 80 && m3 < 90)
            System.out.println("Subject 3 Grade: E");
        else if(m3 >= 70 && m3 < 80)
            System.out.println("Subject 3 Grade: A");
        else if(m3 >= 60 && m3 < 70)
            System.out.println("Subject 3 Grade: B");
        else if(m3 >= 50 && m3 < 60)
            System.out.println("Subject 3 Grade: C");
        else if(m3 >= 0 && m3 < 50)
            System.out.println("Subject 3 Grade: F");
        else
            System.out.println("Subject 3: Invalid Marks");
    }

    public static void main(String args[]) throws IOException
    {
        Student s = new Student();

        s.acceptDetails();
        s.displayDetails();
    }
}
