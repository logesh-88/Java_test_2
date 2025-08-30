package Test2;

public class MultiplicationTable {
    static void printTable(int n, int i) {
        if (i > 10) return;
        System.out.println(n + " x " + i + " = " + (n * i));
        printTable(n, i + 1); 
    }

    public static void main(String[] args) {
        int num = 5; 
        printTable(num, 1);
    }


}
