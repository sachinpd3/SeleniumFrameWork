package testCases;

import java.util.*;

public class Interview1 {

    public static void main(String[] args) {
     int[] arr= {1,1,7,7,7,3,3,3,3};
     // int [] arr = {5,5,5,5,0,2,2,2};
      List<Integer> lt= new ArrayList();
      HashMap<Integer,Integer> mp = new HashMap();
      for(int i : arr){
           Integer val= mp.get(i);
           if(val==null){
               mp.put(i,1);
           }else{
              mp.put(i,val+1);
           }
        }
      System.out.println(mp);
        Set<Integer> st = mp.keySet();
        for(Integer j : st){
        lt.add( mp.get(j));
        }
//System.out.print(lt);
        int max =lt.get(0);
        int min =lt.get(0);
for(Integer j : lt){
    if(j>max){
        max=j;
    }
}

System.out.println("max : "+max);
for(Integer j : lt){
            if(min>j){
                min=j;
            }
        }
//System.out.println(min);
System.out.print(max+min);
    }
}
