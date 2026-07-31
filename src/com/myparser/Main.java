/**
 *  Java program to check if string is a phone number.
 */

package com.myparser;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating parser.
        Pattern pattern = Pattern.compile("[\\+//d]");

        // Creating matcher to check weather is it a phone number.
        Matcher matcher = pattern.matcher("491234356765"); // Output: Not a phone number.

        // Flag to mark e-mail or not.
        boolean matchFound = matcher.find();

        // Printing the result.
        if(matchFound) {
            System.out.println("A phone number.");
        } else {
            System.out.println("Not a phone number.");
        }

        // Creating matcher to check weather is it a phone number.
        Matcher matcher1 = pattern.matcher("+491234356765"); // Output: A phone number.

        // Flag to mark e-mail or not.
        boolean matchFound1 = matcher1.find();

        // Printing the result.
        if(matchFound1) {
            System.out.println("A phone number.");
        } else {
            System.out.println("Not a phone number.");
        }

    }
}