package StudentGradeTracker;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        boolean t=true;
        Scanner sc=new Scanner(System.in);
        while(t)
        {
            System.out.println("***********************MENU**********************");
            System.out.println("1.Input of student data.\n2.Average marks of all students.\n3.Highest marks.\n4.lowest marks\n5.displaying the data.\n6.exit");
            System.out.println("enter your choice: ");
            int ch=sc.nextInt();
            sc.nextLine();
            addition ad=new addition();
            switch (ch) {
                case 1:
                    System.out.println("Enter name of the student: ");
                    String Name=sc.nextLine();
                    System.out.println("Enter marks of that student: ");
                    int Marks=sc.nextInt();
                    ad.input(Name, Marks);
                    break;
                case 2:
                    CalculateAverage.average();
                    break;
                case 3:
                    HighestAndLowest.highest();
                    break;
                case 4:
                    HighestAndLowest.lowest();
                    break;
                case 5:
                    view.display();
                    break;
                case 6:
                    t=false;
                    break;
                default:
                    System.out.println("please choose correct option.");
                    break;
            }
        }
        sc.close();
    }
}
