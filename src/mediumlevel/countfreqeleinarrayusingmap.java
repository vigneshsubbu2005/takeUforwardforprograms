package mediumlevel;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class countfreqeleinarrayusingmap
{
    public static void freq(int arr[],int n)
    {
        LinkedHashMap<Integer,Integer> map=new LinkedHashMap<>(); // Use LinkedHashMap to maintain insertion order
        for(int i=0;i<n;i++)
        {
            if(map.containsKey(arr[i]))
            {
                map.put(arr[i],map.get(arr[i])+1);
            }
            else
            {
                map.put(arr[i],1);
            }
        }
        for(Map.Entry<Integer,Integer> res : map.entrySet())
        {
            System.out.println(res.getKey()+" : "+ res.getValue());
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
        freq(arr,n);
    }
}
