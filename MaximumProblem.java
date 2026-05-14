public class MaximumProblem {
    public static Float testMaximum(Float x, Float y, Float z) {
        Float max = x;
        if (y.compareTo(max) > 0) max = y;
        if (z.compareTo(max) > 0) max = z;
        return max;
    }

    public static void main(String[] args) {
        // TC 1: Max at 1st position
        System.out.println("Max: " + testMaximum(30.0f, 20.0f, 10.0f)); 
        // TC 2: Max at 2nd position
        System.out.println("Max: " + testMaximum(10.0f, 30.0f, 20.0f)); 
        // TC 3: Max at 3rd position
        System.out.println("Max: " + testMaximum(10.0f, 20.0f, 30.0f)); 
    }
}