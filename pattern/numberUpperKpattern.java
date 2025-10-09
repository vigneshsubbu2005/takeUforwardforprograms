package pattern;

import java.util.Scanner;

public class numberUpperKpattern
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int s=2*(n-1);
        for(int i=1;i<=n;i++)
        {
            //number
            for(int j=1;j<=i;j++)
            {
                System.out.print(j);
            }
            //space
            for(int j=1;j<=s;j++)
            {
                System.out.print(" ");
            }
            //number
            for(int j=i;j>=1;j--)
            {
                System.out.print(j);
            }
            System.out.println();
            s=s-2;
        }
    }
}
