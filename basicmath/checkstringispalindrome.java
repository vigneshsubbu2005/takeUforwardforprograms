package basicmath;

import java.util.Scanner;

public class checkstringispalindrome
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int st=0;
        int end=str.length()-1;
        boolean ispalin=true;
        while(st<end)
        {
            if(str.charAt(st)!=str.charAt(end))
            {
                ispalin=false;
                break;
            }
            st++;
            end--;
        }
        if(ispalin)
        {
            System.out.println("palindrome");
        }
        else
        {
            System.out.println("not palindome");
        }
    }
}
