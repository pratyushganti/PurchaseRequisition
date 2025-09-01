package javaPractise;
import java.util.*;
public class reverseOfASentense {


	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	         System.out.println("Enter a String");
	         String str = sc.nextLine();
	         String input = str;
	         String reverse = "";
	         String strArr = input.replace(" ","");
	        String result ="";
	         for(int i=strArr.length()-1;i>=0;i--){
	             reverse+=strArr.charAt(i);
	         }
	         int k=0;
	            for(int j=0;j<str.length();j++){
	                if(str.charAt(j)==' '){
	                    result+=" ";
	                }else{
	                    result+=reverse.charAt(k);
	                    k++;
	                }
	         }
	         System.out.println(result);
	        
	}
	}