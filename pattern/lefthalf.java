package pattern;

import java.util.Scanner;

public class lefthalf
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=2*n-1;i++)
        {
            int st=i;
            if(i>n)
            {
                st=2*n-i;
            }
            for(int j=n;j>=1;j--)
            {
                if(st>=j)
                {
                    System.out.print("*");
                }
               else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
