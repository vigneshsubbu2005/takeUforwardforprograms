package mediumlevel;

import java.util.Scanner;

public class countfreqelementinarray
{
    public static void countfreq(int arr[],int n)
    {
        boolean vis[]=new boolean[n];
        for(int i=0;i<n;i++)
        {
            if(vis[i]==true)
            {
                continue;
            }
            int cnt=1;
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]==arr[j])
                {
                    vis[j]=true;
                    cnt++;
                }
            }
            System.out.println(arr[i]+" : "+cnt);
        }
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        countfreq(arr,n);
    }
}
