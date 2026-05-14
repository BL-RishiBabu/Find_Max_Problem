public class MaximumProblem {
    public static Integer testMaximum(Integer x, Integer y, Integer z) {
        Integer max = x;
        if (y.compareTo(max) > 0) {
            max = y;
        }
        if (z.compareTo(max) > 0) {
            max = z;
        }
        return max;
    }

    public static void main(String[] args) {
        // TC 1: Max at 1st position
        System.out.println("Max: " + testMaximum(30, 20, 10)); 
        // TC 2: Max at 2nd position
        System.out.println("Max: " + testMaximum(10, 30, 20)); 
        // TC 3: Max at 3rd position
        System.out.println("Max: " + testMaximum(10, 20, 30)); 
    }
}