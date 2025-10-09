package basicmath;

import java.util.Scanner;

public class secondsmallestelementinarray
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
        int sml=arr[0];
        int ssml=-1;
        for(int i=0;i<n;i++)
        {
            if(arr[i]<sml)
            {
                ssml=sml;
                sml=arr[i];
            }
            else if(arr[i]>sml && arr[i]<ssml)
            {
                ssml = arr[i];
            }
        }
        System.out.println(ssml);
    }
}
