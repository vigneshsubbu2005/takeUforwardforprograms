package basicmath;

import java.util.Scanner;

public class armstringcheck
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        long sum=0;
        int d=0;
        int t=n;
        while(n>0)
        {
            d++;
            n/=10;
        }
        while(temp>0)
        {
            int last=temp%10;
            sum+=Math.pow(last,d);
            temp/=10;
        }
        if(sum==t)
        {
            System.out.println("armstrong");
        }
        else
        {
            System.out.println("not armstrong");
        }
    }}
