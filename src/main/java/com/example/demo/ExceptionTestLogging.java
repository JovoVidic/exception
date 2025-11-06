package com.example.demo;

import java.util.logging.Level;
import java.util.logging.Logger;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.*;

//Custom Formatter für kompaktes Logging
class CustomFormatter extends Formatter {
 private static final SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

 @Override
 public String format(LogRecord record) {
     String timestamp = sdf.format(new Date(record.getMillis()));
     String level = record.getLevel().getName();
     String source = record.getSourceClassName() + "." + record.getSourceMethodName();
     String message = formatMessage(record);
     return String.format("%s [%s] %s - %s%n", timestamp, level, source, message);
 }
}


public class ExceptionTestLogging {
	private static final Logger logger = Logger.getLogger(ExceptionTest.class.getName());

    static {
        try {
            // Stelle sicher, dass das logs-Verzeichnis existiert
            FileHandler fileHandler = new FileHandler("logs/exception.log", true);
            fileHandler.setFormatter(new CustomFormatter());
            fileHandler.setLevel(Level.ALL);

            logger.addHandler(fileHandler);
            logger.setLevel(Level.ALL);

            // Optional: Konsolen-Logging deaktivieren, nur Datei
            logger.setUseParentHandlers(false);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        ExceptionTestLogging tester = new ExceptionTestLogging();

        // Test 1: normale Division
        tester.divideNumbers(10, 2);

        // Test 2: Division durch Null
        tester.divideNumbers(10, 0);
        
        // Test 3: Division allgemein:
        tester.divideNumbers(15, 5);
        
        // Test 4: Division mit 0
        tester.divideNumbers(0, 7);
    }

    public void divideNumbers(int a, int b) {
        try {
            System.out.println("Versuche, " + a + " durch " + b + " zu teilen.");
            int result = a / b;
            System.out.println("Ergebnis: " + result);
            logger.info("Ergebnis: " + result);
        } catch (ArithmeticException e) {
            logger.log(Level.SEVERE, "Fehler: Division durch Null!", e);
        } finally {
            System.out.println("Division abgeschlossen.\n");
        }
    }
}
