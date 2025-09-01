package javaPractise;

public class SumUntillSingleDigit {

	    public static void main(String[] args) {
	        int n =123897;
	         int tempN = 0;
	         int sum=n;
	         if(n <10){
	           System.out.println("sum until single digit is : "+tempN);   
	         }else{
	        while(sum>9){
	        tempN = sum;
	        sum=0;
	    while(tempN!=0){
	        sum +=tempN%10;
	        tempN/=10;
	    }
	        }
	        System.out.println("sum until single digit is : "+sum);
	         }
	    }
	}
