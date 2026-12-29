package ca.bcit.comp2522.maps.emailinfo;

/**
 * EmailInfoDemo.
 *
 * @author BCIT
 * @version 2027
 */
public final class EmailInfoDemo {

    private EmailInfoDemo() {
    }

    /**
     * Drives the program.
     *
     * @param args unused
     */
    // Checkstyle reports that this method has more than 20 statements. It is
    // the main method of a demonstration, which runs its steps in order, so
    // the violation stands deliberately. The Style Guide exempts main.
    public static void main(final String[] args) {
        EmailInfo myAddressBook = new EmailInfo();
        myAddressBook.addFriend("Dorota", "dot@gmail.com");
        myAddressBook.addFriend("Elzbieta", "beth@gmail.com");
        myAddressBook.addFriend("Fryderyk", "fred@gmail.com");
        myAddressBook.addFriend("Adam", "adam@gmail.com");
        myAddressBook.addFriend("Benedykt", "ben@gmail.com");
        myAddressBook.addFriend("Cyryl", "rys@gmail.com");
        myAddressBook.addFriend("Francine", "francine@gmail.com");
        System.out.println("Invoking listAll");
        myAddressBook.listAll();
        System.out.println("Invoking listSorted1");
        myAddressBook.listSorted1();
        System.out.println("Invoking listSorted2");
        myAddressBook.listSorted2();

        System.out.println("Invoking getAddress");
        System.out.println(myAddressBook.getAddress("Fryderyk"));
        System.out.println("Invoking findFriends");
        myAddressBook.findFriends("fred@gmail.com");
        System.out.println("Invoking removeFriend");
        myAddressBook.removeFriend("francine");
        System.out.println("Invoking findFriends");
        myAddressBook.findFriends("francine@gmail.com");
        System.out.println("Invoking listAll");
        myAddressBook.listAll();
        System.out.println("Invoking listSorted1");
        myAddressBook.listSorted1();
    }
}
