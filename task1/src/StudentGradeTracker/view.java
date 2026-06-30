package StudentGradeTracker;

public class view {
    static void display()
    {
        System.out.println("Name              Marks");
        for(int i=0;i<addition.Marks.size();i++)
        {
            System.out.println(addition.Name.get(i)+"            "+addition.Marks.get(i));
        }
    }
}
