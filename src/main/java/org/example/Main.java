package org.example;
public class Main {
    public static void main(String[] args) {

        String name;

        if (args.length > 0) {
            name = args[0];   // Take user input
        } else {
            name = "World";   // Default value
        }

        System.out.println("Hello " + name);
    }
}
