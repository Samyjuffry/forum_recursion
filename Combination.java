package RecursiveImplementation;

public class Combination {

    public static int combinationRecursive(int n, int r) {
        if (r == 0 || r == n) return 1;
        return combinationRecursive(n - 1, r - 1) 
             + combinationRecursive(n - 1, r);
    }

    public static int combinationIterative(int n, int r) {
        if (r < 0 || r > n) return 0;

        r = Math.min(r, n - r);
        int result = 1;

        for (int i = 0; i < r; i++) {
            result = result * (n - i) / (i + 1);
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(combinationRecursive(5, 2));
        System.out.println(combinationIterative(5, 2));
    }
}