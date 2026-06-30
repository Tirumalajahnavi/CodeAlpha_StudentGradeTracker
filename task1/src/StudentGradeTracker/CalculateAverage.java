package StudentGradeTracker;

public class CalculateAverage {
    static void average()
    {
        int sum=0;
        for(int i=0;i<addition.Marks.size();i++)
        {
            sum=sum+addition.Marks.get(i);
        }
        float avg=sum/addition.Marks.size();
        System.out.println("Average marks of all the students is: "+avg);
    }
}
