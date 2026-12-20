package com.demo;
 
// Plain Java static helpers that DRL can import with "import function"
public class Utils {                           // static helpers for DRL rules
    public static String inr(double value) {
        return String.format("Rs %,.0f", value);
    }
}
