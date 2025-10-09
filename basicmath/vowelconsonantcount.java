package basicmath;

import java.util.Scanner;

public class vowelconsonantcount
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String vowel="aeiou";
        int v=0,c=0;
        for(char ch : str.toCharArray())
        {
            if(vowel.indexOf(ch)!=-1)
            {
                v++;
            }
            else if(Character.isLetter(ch))
            {
                c++;
            }
        }
        System.out.println("vowel "+v);
        System.out.println("consonant "+c);
    }
}
