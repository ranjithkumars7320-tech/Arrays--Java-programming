import java.util.Arrays;
class Length {
    static double[] computeDailyBalances(double initialCapital, double[] factors) {
        double[] balance = factors.clone();
        Arrays.parallelPrefix(balance, (a,b) -> a*b);
        for(int i = 0; i < balance.length; i++)
            balance[i] *= initialCapital;
        Arrays.stream(balance).forEach(x -> {
            if(!Double.isFinite(x)) throw new ArithmeticException();
        });
        return balance;
    }
    public static void main(String[] args) {
        System.out.println(Arrays.toString(
            computeDailyBalances(1000, new double[]{1.01,0.99,1.02})));
    }
}