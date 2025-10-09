package pattern;

import java.util.Scanner;

public class diamondusingleftandreverseleft
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //left
        for(int i=1;i<=n-1;i++)
        {
            for(int j=n;j>=1;j--)
            {
                if(i>=j)
                {
                    System.out.print("* ");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        //reverseleft
        for(int i=1;i<=n;i++)
        {
            for(int k=1;k<i;k++)
            {
                System.out.print(" ");
            }
            for(int j=n;j>=i;j--)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
