import java.util.Arrays;
import java.util.Collections;
import java.util.List;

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

    @SafeVarargs
    public static <T extends Comparable<T>> T testMaximum(T... values) {
        List<T> list = Arrays.asList(values);
        Collections.sort(list);
        return list.get(list.size() - 1);
    }
}