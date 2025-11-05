public class Sc2 {
    public static long power(long base, int exp){
        // Base case
        if(exp == 0) return 1;
        // Recursive case
        return base * power(base,exp-1);
    }
}
