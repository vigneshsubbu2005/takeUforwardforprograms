package sorting;

import java.util.Scanner;

public class bubblesort
{
    static void swap(int arr[],int l,int r)
    {
        int t=arr[l];
        arr[l]=arr[r];
        arr[r]=t;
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
        for(int i=n;i>0;i--)
        {
            int swaped=0;
            for(int j=0;j<i-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    swap(arr,j,j+1);
                    swaped=1;
                }
            }
            if(swaped==0)
            {
                break;
            }
        }
        for(int i=0;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
}
