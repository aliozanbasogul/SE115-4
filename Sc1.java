public class Sc1 {
    public static int sumDigits(int n) {
        // Base case
        if(n < 10) return n;
        // Recursive step
        return (n % 10)+sumDigits(n / 10);
    }
    }

