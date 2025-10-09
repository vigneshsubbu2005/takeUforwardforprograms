package basicmath;

import java.util.Scanner;

public class findduplicateusingfreqarray
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int freq[]=new int[n];
        for(int num : arr)
        {
            if(freq[num]==1)
            {
                System.out.println(num);
            }
            freq[num]++;
        }
    }
}
