public class Fibonacci {
    public static void main(String[] args) {
        int n = 50; 
        long a = 0, b = 1; 

        System.out.println("Числа Фибоначчи:");
        for (int i = 1; i <= n; i++) {
            System.out.println(a + " ");
            long c = a + b;
            a = b;
            b = c;
        }
    }
}
