package com.nt.main;

import com.nt.ston.Printer;

public class SingletonTest {

    public static void main(String[] args) {

        Printer printer = Printer.getInstance();
        Printer printer1 = Printer.getInstance();

        System.out.println(printer.hashCode() + " " + printer1.hashCode());

        System.out.println("...................................");

        System.out.println("printer == printer1 ? " + (printer == printer1));
    }
}