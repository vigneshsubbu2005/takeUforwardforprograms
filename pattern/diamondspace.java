package pattern;
import java.util.*;
public class diamondspace
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int s=0;
        for(int i=0;i<n;i++)
        {
            //star
            for(int j=1;j<=n-i;j++)
            {
                System.out.print("*");
            }
            //space
            for(int j=1;j<=s;j++)
            {
                System.out.print(" ");
            }
            //star
            for(int j=1;j<=n-i;j++)
            {
                System.out.print("*");
            }
            s+=2;
            System.out.println();
        }

        int si=2*n-2;
        for(int i=1;i<=n;i++)
        {
            //star
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            //space
            for(int j=1;j<=si;j++)
            {
                System.out.print(" ");
            }
            //star
            for(int j=1;j<=i;j++)
            {
                System.out.print("*");
            }
            si-=2;
            System.out.println();
        }
    }
}
