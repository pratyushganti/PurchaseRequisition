package javaPractise;

public class reverseOfStringArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "welcome to java programing";
		String[] strArr = s.split(" ");
		String output ="";
		for(int i=strArr.length-1;i>=0;i--) {
			output +=" "+strArr[i]; 
		}
		System.out.println(output);

	}

}
