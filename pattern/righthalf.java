package pattern;

import java.util.Scanner;

public class righthalf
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
            for(int j=1;j<=st;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
