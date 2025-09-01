package javaPractise;

public class PrintDupilcates {
public static void main(String args[]) {
	int a[] = {2,1,3,2,3,4};
	boolean[] flag = new boolean[256];
	for(int i=0;i<a.length;i++) {
		if(flag[a[i]] == true){
			continue;
		}
		int count = 0;
		for(int j=0;j<a.length;j++) {
			int value = a[j];
			if(a[i] == a[j] && i!=j && flag[value] == false) {
				count++;
				flag[value] = true;
				break;
			}
			
			}
		if(count == 1) {
			System.out.print(","+a[i]);
		}
	}
}
}
