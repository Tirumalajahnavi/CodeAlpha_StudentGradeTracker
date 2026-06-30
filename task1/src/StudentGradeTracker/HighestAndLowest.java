package StudentGradeTracker;

public class HighestAndLowest {
    static void highest()
    {
        int high=addition.Marks.get(0);
        String name_high=addition.Name.get(0);
        for (int j= 1; j<addition.Marks.size(); j++)
        {
            if(addition.Marks.get(j)>high)
            {
                high=addition.Marks.get(j);
                name_high=addition.Name.get(j);
            }
        }
        System.out.println(name_high+" got highest marks and the marks are "+high);
    }
    static void lowest()
    {
        int low=addition.Marks.get(0);
        String name_low=addition.Name.get(0);
        for(int i=1;i<addition.Marks.size();i++)
        {
            if(addition.Marks.get(i)<low)
            {
                low=addition.Marks.get(i);
                name_low=addition.Name.get(i);
            }
        }
        System.out.println(name_low+" got lowest marks and the marks are "+low);
    }
}
