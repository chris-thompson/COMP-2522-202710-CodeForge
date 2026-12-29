package ca.bcit.comp2522.scanner;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

/**
 * Demonstrates the use of Scanner to read file input and parse it using
 * alternative delimiters.
 *
 * @author Lewis and Loftus 9e
 * @author BCIT
 * @version 2027
 */
public final class URLDissector {

    private URLDissector() {
    }

    /**
     * Reads URLs from a file and prints their path components.
     *
     * @param args command line arguments (unused)
     * @throws IOException if there is an error reading the file
     */
    public static void main(final String[] args) throws IOException {
        final Scanner fileScan =
                new Scanner(new File("urls.inp"));

        // One approach: read and process each line of a file
        while (fileScan.hasNextLine()) {

            String url = fileScan.nextLine();
            System.out.println("URL: " + url);

            Scanner urlScan = new Scanner(url);
            urlScan.useDelimiter("/");

            // Prints each part of the url
            while (urlScan.hasNext()) {
                System.out.println("   " + urlScan.next());
            }
            urlScan.close();
            System.out.println();
        }

        fileScan.close();

        // Another approach: read the whole file into one String
        Path path = Path.of("urls.inp");
        String contents = Files.readString(path);
        System.out.println(contents);

    }
}
