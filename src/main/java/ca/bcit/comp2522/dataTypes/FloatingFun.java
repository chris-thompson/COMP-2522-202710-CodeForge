package ca.bcit.comp2522.dataTypes;

/**
 * Demonstrates some floating point number properties.
 *
 * @author BCIT
 * @version 2027
 */
public final class FloatingFun {

    private FloatingFun() { }

    /**
     * Drives the program.
     * @param args unused
     */
    public static void main(final String[] args) {

        final double aValue = 1.0 / 0;
        System.out.println(aValue);

        final double anotherValue = -1.0 / 0;
        System.out.println(anotherValue);

        // Zero divided by zero has no sensible answer, so the result is NaN,
        // which is short for "not a number".
        final double notANumber = 0.0 / 0;
        System.out.println(notANumber);

        // Integers have no infinity and no NaN. Both operands here are int, so
        // this would throw an ArithmeticException:
        //     double yetAnotherValue = 0 / 0;
        //     System.out.println(yetAnotherValue);
    }
}
