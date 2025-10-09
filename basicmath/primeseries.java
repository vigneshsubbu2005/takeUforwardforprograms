package basicmath;

import java.util.Scanner;

public class primeseries
{
    public  static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            boolean isprime=true;
            if(i<=1)
            {
                isprime=false;
            }
            else
            {
                for(int j=2;j<=i/2;j++)
                {
                    if(i%j==0)
                    {
                        isprime = false;
                        break;
                    }
                }
            }
            if(isprime)
            {
                System.out.print(i+" ");
            }
        }
    }
}
