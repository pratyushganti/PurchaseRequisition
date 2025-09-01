package javaPractise;

public class recursionToPrintNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num =100;
		printNum(num);

	}
	public static void printNum(int num) {
		if(num>=0) {
			System.out.print(num+" ");
			num--;
			printNum(num);
		}
		}
	}
