package h2;

public class H2_main {
    public static void main(String[] args) {
        benchmark(30);
    }

    public static int fibonacci(int n) {
        if (n == 1 || n == 2) return 1;
        return fibonacci(n-1) + fibonacci(n-2);
    }

    private static int[] cache = new int[1000];

    public static int fibonacciCached(int n) {
        if (n == 1 || n == 2) return 1;
        if (cache[n] != 0) return cache[n];
        int fib = fibonacciCached(n-1) + fibonacciCached(n-2);
        cache[n] = fib;
        return fib;
    }

    public static int fibonacciLoop(int n) {
        if (n == 1 || n == 2) return 1;
        int a = 1;
        int b = 1;
        for (int i = 0; i < n - 2; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    public static void benchmark(int n) {
        long a, b;

        a = System.nanoTime();
        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacci(i) + ", ");
        }
        System.out.println();
        b = System.nanoTime();
        System.out.println("Elapsed nanoseconds (fibonacci): " + (b - a));

        a = System.nanoTime();
        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacciCached(i) + ", ");
        }
        System.out.println();
        b = System.nanoTime();
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + (b - a));

        a = System.nanoTime();
        for (int i = 1; i <= n; i++) {
            System.out.print(fibonacciLoop(i) + ", ");
        }
        System.out.println();
        b = System.nanoTime();
        System.out.println("Elapsed nanoseconds (fibonacciLoop): " + (b - a));
    }
}
