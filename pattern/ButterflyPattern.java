package pattern;

import java.util.Scanner;

public class ButterflyPattern
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int s=2*n-2;
        for(int i=1;i<=2*n-1;i++)
        {
            int st=i;
            if(i>n)
            {
                st=2*n-i;
            }
            //star
            for(int j=1;j<=st;j++)
            {
                System.out.print("*");
            }
            //space
            for(int j=1;j<=s;j++)
            {
                System.out.print(" ");
            }
            //star
            for(int j=1;j<=st;j++)
            {
                System.out.print("*");
            }
            System.out.println();
            if(i<n)
            {
                s-=2;
            }
            else
            {
                s+=2;
            }
        }
    }
}
