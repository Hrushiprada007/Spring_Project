package com.nt.ston;

public class Printer {

    private static Printer INSTANCE; // reference variable to hold single object

    // private constructor
    private Printer() {
        System.out.println("Printer: 0-arg Constructor");
    }

    // static factory method
   
    public static Printer getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new Printer();
        }
        return INSTANCE;
    }

    public void print(String  data) {
        System.out.println(data);
    }
 
}