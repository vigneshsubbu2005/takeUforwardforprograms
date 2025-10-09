package basicmath;

import java.util.Scanner;

public class countdigit
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
//        int cnt=0;
//        while(n>0)
//        {
//            int rem=n%10;
//            cnt+=1;
//            n/=10;
//        }
//        System.out.println(cnt);
        int len=(int) Math.log10(Math.abs(n))+1; //abs take negative number also
        System.out.println(len);
    }
}
