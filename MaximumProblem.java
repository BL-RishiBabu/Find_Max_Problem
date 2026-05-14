public class MaximumProblem {
    public static <T extends Comparable<T>> T testMaximum(T x, T y, T z) {
        T max = x;
        if (y.compareTo(max) > 0) {
            max = y;
        }
        if (z.compareTo(max) > 0) {
            max = z;
        }
        return max;
    }

    public static void main(String[] args) {
        // TC 1: Max at 2nd position
        System.out.println("Max: " + testMaximum("Apple", "Peach", "Banana"));
    }
}