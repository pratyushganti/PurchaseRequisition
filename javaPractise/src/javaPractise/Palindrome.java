package javaPractise;

import java.util.*;

class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer");
        int n = sc.nextInt();
        int expectedNum =n , rev=0,rem=0;
        while(n!=0){
            rev = rev * 10+ n%10;
          n=n/10;
        }
        if(expectedNum == rev) {
        	  System.out.println("given number is a palindrome");
        }else {
        	 System.out.println("given number is not a palindrome");
        }
        System.out.println("reversed num --> "+rev);
        
    }
}