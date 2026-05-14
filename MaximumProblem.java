import java.util.Arrays;

public class MaximumProblem {
    public static void main(String[] args) {

        FinalGenericMaximum<Integer> intMax = new FinalGenericMaximum<>(3, 4, 5);
        System.out.println("Max: " + intMax.testMaximum());
    }
}

class FinalGenericMaximum<T extends Comparable<T>> {
    T[] values;

    @SafeVarargs
    public FinalGenericMaximum(T... values) {
        this.values = values;
    }

    public T testMaximum() {
        T max = testMaximum(values);
        printMax(max);
        return max;
    }

    @SafeVarargs
    public static <T extends Comparable<T>> T testMaximum(T... values) {
        Arrays.sort(values);
        return values[values.length - 1];
    }

    public static <T> void printMax(T max) {
        System.out.println("The maximum value is: " + max);
    }
}