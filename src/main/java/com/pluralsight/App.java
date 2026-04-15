package com.pluralsight;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class App 
{
    public static String formatFullName(String fullName) {
        String[] nameParts = fullName.split(" ");
        String firstName = nameParts[0];
        String middleName = nameParts.length > 2 ? nameParts[1] : "";
        String lastName = nameParts.length > 1 ? nameParts[nameParts.length - 1] : "";

        return lastName + ", " + firstName + (middleName != "" ? " " + middleName : "");
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter your name: ");
        String name = scanner.nextLine();

        System.out.print("What date will you be coming (MM/dd/yyyy)? ");
        String date = scanner.nextLine();
        LocalDate reservationDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("MM/dd/yyyy"));

        System.out.print("How many tickets would you like? ");
        int numberOfTickets = scanner.nextInt();

        System.out.printf("\n%d %s reserved for %s under %s\n", numberOfTickets, numberOfTickets == 1 ? "ticket" : "tickets", reservationDate, formatFullName(name));
        scanner.close();
    }
}
