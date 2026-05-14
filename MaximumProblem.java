public class MaximumProblem {
    public static void main(String[] args) {

        GenericMaximum<Integer> intMax = new GenericMaximum<>(3, 4, 5);
        System.out.println("Max: " + intMax.testMaximum());
    }
}

class GenericMaximum<T extends Comparable<T>> {
    T x, y, z;

    public GenericMaximum(T x, T y, T z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public T testMaximum() {
        return GenericMaximum.testMaximum(x, y, z);
    }

    public static <T extends Comparable<T>> T testMaximum(T x, T y, T z) {
        T max = x;
        if (y.compareTo(max) > 0) max = y;
        if (z.compareTo(max) > 0) max = z;
        return max;
    }
}