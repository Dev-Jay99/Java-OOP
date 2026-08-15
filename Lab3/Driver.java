public class Driver
{
    public static void main(String[]args)
    {
        Point[] points ={
            new Point(2,3),
            new Point(5,7),
            new Point(2,3),
            new Point(10,4),
            new Point(5,7)
        };
        int distinct =0;
        for(int i=0;i<points.length;i++)
        {
            boolean alreadyExists = false;
            for(int j=0;j<i;j++)
            {
                if(points[i].equals(points[j]))
                {
                    alreadyExists=true;
                    break;
                }
            }
            if(!alreadyExists)
            {
                distinct++;
            }
        }
        System.out.println("Distinct:"+distinct);
    }
}