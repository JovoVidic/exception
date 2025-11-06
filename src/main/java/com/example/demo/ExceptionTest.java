package com.example.demo;

public class ExceptionTest {
	public static void main(String[] args) {
        ExceptionTest tester = new ExceptionTest();

        // Test 1: normale Division
        tester.divideNumbers(10, 2);

        // Test 2: Division durch Null
        tester.divideNumbers(10, 0);
    }

    public void divideNumbers(int a, int b) {
        try {
            System.out.println("Versuche, " + a + " durch " + b + " zu teilen.");
            int result = a / b; // Kann ArithmeticException werfen
            System.out.println("Ergebnis: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Fehler: Division durch Null ist nicht erlaubt!");
            e.printStackTrace(); // gibt detaillierte Exception Infos aus
        } finally {
            System.out.println("Division abgeschlossen.\n");
        }
    }

}
