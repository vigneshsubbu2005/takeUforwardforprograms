package basicmath;

import java.util.Scanner;

public class print1tonreursion
{
    public static void fact(int i,int n)
    {
        if(i>n)
        {
            return;
        }
        System.out.println(i);
        fact(i+1,n);
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        fact(1,n);
    }
}
