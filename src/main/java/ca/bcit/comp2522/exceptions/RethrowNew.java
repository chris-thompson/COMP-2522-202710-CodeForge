package ca.bcit.comp2522.exceptions;

/**
 * A checked exception.
 */
class FirstCheckedException extends Exception {
    /** Version marker for serialization. Every exception is Serializable, so we declare one. */
    private static final long serialVersionUID = 1L;

    /**
     * Constructs an object of type FirstCheckedException.
     * @param string a description of the exceptional situation
     */
    FirstCheckedException(final String string) {
        super(string);
    }
}

/**
 * A checked exception.
 */
class SecondCheckedException extends Exception {
    /** Version marker for serialization. Every exception is Serializable, so we declare one. */
    private static final long serialVersionUID = 1L;

    /**
     * Constructs an object of type SecondCheckedException.
     * @param string a description of the exceptional situation
     */
    SecondCheckedException(final String string) {
        super(string);
    }
}

/**
 * Demonstrates catching one exception and throwing a different one.
 *
 * The new exception does not keep the old one as its cause, so the stack trace
 * that ends the program says nothing about FirstCheckedException. Compare this
 * with AgeReader, which passes the cause along.
 *
 * @author BCIT
 * @version 2027
 */
final class RethrowNew {

    private RethrowNew() {
    }

    /**
     * Throws an exception.
     * @throws FirstCheckedException every single time
     */
    public static void someUsefulMethod() throws FirstCheckedException {
        System.out.println("originating the exception in someUsefulMethod()");
        throw new FirstCheckedException("Thrown from someUsefulMethod()");
    }

    /**
     * Drives the program.
     * @param args unused
     * @throws SecondCheckedException often
     */
    public static void main(final String[] args) throws SecondCheckedException {
        try {
            someUsefulMethod();
        } catch (FirstCheckedException e) {
            System.err.println("Caught in main, e.printStackTrace():");
            e.printStackTrace(System.err);
            System.err.println("About to throw a new SecondCheckedException");
            throw new SecondCheckedException("from main()");
        }
    }
}
