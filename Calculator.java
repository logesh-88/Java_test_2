package Test2;

public class Calculator {
	public static void main(String[] args) {
        int a = 10, b = 5;
        char op = '+'; // try -,*,/,% etc.
        
        switch (op) {
            case '+': System.out.println("Sum = " + (a + b)); break;
            case '-': System.out.println("Diff = " + (a - b)); break;
            case '*': System.out.println("Product = " + (a * b)); break;
            case '/': System.out.println("Quotient = " + (a / b)); break;
            case '%': System.out.println("Remainder = " + (a % b)); break;
            default: System.out.println("Invalid operator");
        }
    }

}
