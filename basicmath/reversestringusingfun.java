package basicmath;

import java.util.Scanner;

public class reversestringusingfun
{
//    public static String reverse(String str)
//    {
//        char ch[]=str.toCharArray();
//        int left=0;
//        int right=ch.length-1;
//        while(left<right)
//        {
//            char temp=ch[left];
//            ch[left]=ch[right];
//            ch[right]=temp;
//            left++;
//            right--;
//        }
//        return new String(ch);
//
//    }
    public static boolean reverse(String str)
    {
        char ch[]=str.toCharArray();
        int left=0;
        int right=ch.length-1;
        while(left<right)
        {
            char temp=ch[left];
            ch[left]=ch[right];
            ch[right]=temp;
            left++;
            right--;
        }
        String rev=new String(ch);
        return str.equals(rev);
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<n;i++)
        {
            String str=sc.nextLine();
            System.out.println(reverse(str));
        }
    }
}
