package pattern;

import java.util.Scanner;

public class charrighttriangle
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        for(int i=0;i<n;i++)
        {
            char c=(char)('A'+i);
            for(int j=0;j<=i;j++)
            {
                System.out.print(c);
            }
            System.out.println();
        }
    }
}
