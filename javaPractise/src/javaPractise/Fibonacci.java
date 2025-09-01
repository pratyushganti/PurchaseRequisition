package javaPractise;

import java.util.Scanner;

class Fibonacci {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	         System.out.println("Enter the range of the fibonacci");
	         int n = sc.nextInt();
	        int a=0,b=1;
	         System.out.println("the fibonacci series result is below ");
	        System.out.print(a+" "+b);
	        for(int i=2;i<=n;i++){
	            int c =a+b;
	            System.out.print(" "+c);
	            b=a;
	            a=c;

	        }
	       
	        
	    }
	}