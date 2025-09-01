package javaPractise;

import java.util.*;

class reverseAStringUsingSplit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter a String");
         String str = sc.nextLine();
         String[] strArr = str.split(" ");
         String[] resultArr =new String[strArr.length];
         for(int i=0;i<strArr.length;i++){
             String resultString = "";
             for(int j=strArr[i].length()-1;j>=0;j--){
                 resultString +=strArr[i].charAt(j);
             }
             resultArr[i] =resultString;
         }
         for(int i=0;i<resultArr.length;i++){
             System.out.print(resultArr[i]+" ");
         }
         
    }
}
