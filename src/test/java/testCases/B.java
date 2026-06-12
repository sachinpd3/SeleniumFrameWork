package testCases;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

class A
{

    String a="hi";
    public A(String b)
    {
        System.out.println(b);
        a=b;
    }

    public void prinnt()
    {

        System.out.print(a);
    }

}

public class B
{
    public static void main(String[] args) {
       String str1 ="automation";
       char[] cd=str1.toCharArray();
        List<Character> lt = new ArrayList<>();
        for(char c: cd){
            if(!lt.contains(c)){
                lt.add(c);
            }else{
                System.out.println("duplicate "+c);
            }
        }








}}