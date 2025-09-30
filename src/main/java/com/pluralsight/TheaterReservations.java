package com.pluralsight;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Formatter;
import java.util.Scanner;

public class TheaterReservations {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please Enter Your Name");
        String name = input.nextLine().trim();
        System.out.println("Please Enter Date (mm/dd/yy)");
        String date = input.nextLine();
        System.out.println("Please Enter How Many Tickets");
        String ticket = input.nextLine();


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yy");
        LocalDate reserveDate = LocalDate.parse(date,formatter);
        int ticketNum = Integer.parseInt(ticket);

        if (ticketNum == 1){
            System.out.printf("%s Ticket Reserved for %s Under %s",ticketNum,reserveDate,name);
        }
        else {
            System.out.printf("%s Tickets Reserved for %s Under %s",ticketNum,reserveDate,name);
        }



    }
}
