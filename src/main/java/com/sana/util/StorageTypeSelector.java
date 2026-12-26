package com.sana.util;

import java.util.Scanner;

public class StorageTypeSelector {

    public String selectStorageType(Scanner scanner) {

        while (true) {

            System.out.println("\n========== STORAGE TYPE ==========");
            System.out.println("1. In-Memory Repository");
            System.out.println("2. CSV Repository");
            System.out.print("\nEnter your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    System.out.println("In-Memory Repository selected.");
                    return "memory";

                case "2":
                    System.out.println("CSV Repository selected.");
                    return "csv";

                default:
                    System.out.println("Invalid choice! Please select 1 or 2.");
            }
        }
    }
}