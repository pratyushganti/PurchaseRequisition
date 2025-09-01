package javaPractise;
import java.util.*;
public class HashMapFrequency {
	    public static void main(String[] args) {
	        Map<Integer,Integer> map = new HashMap<>();
	         int a[] = {1,2,3,3,1,6,7,6,9,1,3};
	         //int count = 1;
	         for(int i=0;i<a.length;i++){
	             if(map.containsKey(a[i])){
	                 int count = map.get(a[i]) + 1;
	                 //count++;
	                 map.put(a[i],count);
	             }else{
	                 map.put(a[i],1);
	             }
	         }
	         for(Map.Entry<Integer,Integer> entry : map.entrySet()){
	             System.out.println(entry.getKey()+" "+entry.getValue());
	         }
	        System.out.println(map);
	    }
	}
