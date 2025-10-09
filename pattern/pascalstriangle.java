package pattern;
import java.util.ArrayList;
import java.util.Scanner;
public class pascalstriangle
{
    public static ArrayList<Long> genetaterow(int row)
    {
        long val=1;
        ArrayList<Long> current=new ArrayList<>();
        current.add(val);
        for(int col=1;col<row;col++)
        {
            val=val*(row-col);
            val=val/col;
            current.add(val);
        }
        return current;
    }

    public static ArrayList<ArrayList<Long>> generatepascel(int n)
    {
        ArrayList<ArrayList<Long>> triangle=new ArrayList<>();
        for(int i=1;i<=n;i++)
        {
            triangle.add(genetaterow(i));
        }
        return triangle;
    }

    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<ArrayList<Long>> pascel= generatepascel(n);
        for(ArrayList<Long> row : pascel)
        {
            for(Long num : row)
            {
                System.out.print(num+" ");
            }
            System.out.println();
        }
    }
}