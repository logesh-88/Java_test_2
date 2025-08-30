package Test2;

public class SumEvenOdd {
	 public static void main(String[] args) {
	        int n = 20;
	        int evenSum = 0, oddSum = 0;
	        
	        for (int i = 1; i <= n; i++) {
	            if (i % 2 == 0) evenSum += i;
	            else oddSum += i;
	        }
	        
	        System.out.println("Sum of even = " + evenSum);
	        System.out.println("Sum of odd = " + oddSum);
	    }

}
