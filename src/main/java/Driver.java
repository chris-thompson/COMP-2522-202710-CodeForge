/**
 * Shows two things that are new in Java 25.
 *
 * A constructor may now have statements before its call to super() or this(),
 * and a main method no longer has to be public or to accept a String[].
 * Nothing calls the constructor here. It is only an example of the syntax.
 *
 * @author BCIT
 * @version 2027
 */
public final class Driver {

    private Driver() {
        System.out.println("Hello");
        super();
    }

    /**
     * Drives the program.
     */
    static void main() {
        System.out.println("Hello world!");
    }
}
