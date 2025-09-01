package javaPractise;

import java.util.HashMap;
import java.util.Map;

public class CountingTheFrequencyOfElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Map<Integer,Integer> = new HashMap<>();
 int a[] = {1,2,3,3,1,6,7,6,9,1,3};
 Map<Integer,Integer> map = new HashMap<>(a.length);
 boolean[] flag = new boolean[256];
 for(int i=0;i<a.length;i++) { 
	 if(flag[a[i]] == true) {
		 continue;
	 }
	 int count =1;
	 for(int j =i+1;j<a.length;j++) {
		 if(a[i] == a[j]) {
			 count++;
			 flag[a[j]] =true;
		 }
 }
	 map.put(a[i], count);
	}
 for(Map.Entry<Integer,Integer> entry : map.entrySet()) {
	 System.out.println(entry.getKey()+" "+entry.getValue());
 }

}
}
