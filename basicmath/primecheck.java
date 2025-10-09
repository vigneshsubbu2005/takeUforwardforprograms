package basicmath;

import java.util.Scanner;

public class primecheck
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
            boolean isprime=true;
            if(n<=1)
            {
                isprime=false;
            }
            else
            {
                for(int j=2;j<=n/2;j++)
                {
                    if(n%j==0)
                    {
                        isprime = false;
                        break;
                    }
                }
            }
            if(isprime)
            {
                System.out.print("prime");
            }
            else
            {
                System.out.println("not prime");
            }
    }
}
