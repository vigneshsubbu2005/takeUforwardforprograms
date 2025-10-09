package pattern;

import java.util.Scanner;

public class hourglasspattern
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<2*n-1;i++)
        {
            int st=i;
            if(i>=n)
            {
                st=2*n-i-2;
            }
            //space
            for(int j=0;j<st;j++)
            {
                System.out.print(" ");
            }
            //star
            for(int j=0;j<2*(n-st)-1;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
