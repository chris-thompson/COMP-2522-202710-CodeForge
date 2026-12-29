package ca.bcit.comp2522.generics;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Adds all numbers.  Or does it? Oh no!
 *
 * @author BCIT
 * @version 2027
 */
public final class TotalNumbersProblem {

    /** Sample integers to total. */
    private static final Integer[] INTEGERS = {1, 2, 3, 4};

    private TotalNumbersProblem() {
    }

    /**
     * Drives the program.
     *
     * @param args unused
     */
    public static void main(final String[] args) {
        ArrayList<Integer> integerList = new ArrayList<>();
        Collections.addAll(integerList, INTEGERS);

        System.out.printf("integerList contains: %s\n", integerList);
        // This line will not compile. An Integer is a Number, but an
        // ArrayList<Integer> is NOT an ArrayList<Number>. TotalNumbersBound and
        // TotalNumbersWildcard show two ways to fix it.
        // System.out.printf("Total of the elements in integerList: %.1f\n", sum(integerList));
    }

    /**
     * Accepts a list of Number and returns the sum.
     *
     * @param list of Number
     * @return sum as a double
     */
    public static double sum(final ArrayList<Number> list) {
        double total = 0;
        for (Number element : list) {
            total += element.doubleValue();
        }
        return total;
    }
}
