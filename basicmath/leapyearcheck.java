package basicmath;

import java.util.Scanner;

public class leapyearcheck
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        if((year%4==0 && year%100!=0) || year%400==0)
        {
            System.out.println("leapyear");
        }
        else
        {
            System.out.println("Not leapyear");
        }
    }
}
