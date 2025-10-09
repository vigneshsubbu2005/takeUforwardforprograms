package basicmath;

import java.util.Scanner;

public class lengthofstring
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int cnt=0;
        for(char ch : str.toCharArray())
        {
            cnt++;
        }
        System.out.println(cnt);
    }
}
