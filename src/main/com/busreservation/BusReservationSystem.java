package com.busreservation;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BusReservationSystem {
    public static void main(String[] args) {
        //Routes
        Route route = new Route("R001", "Chennai", "Banglore", new String[] {"Vellore", "Hosur"}, 180, 4.0);
        Bus acBus = new Bus("B001", "BUS-1001", true, 4, 4);
        Bus nonAcBus = new Bus("B002", "BUS-1002", false, 4, 4);

        //Scheduling
        Schedule schedule1 = new Schedule("S001", acBus, route,
                LocalDateTime.of(2026, 5, 10, 9, 0),
                LocalDateTime.of(2026, 5, 10, 13, 0));
        Schedule schedule2 = new Schedule("S002", nonAcBus, route,
                LocalDateTime.of(2026, 5, 10, 10, 0),
                LocalDateTime.of(2026, 5, 10, 14, 30));

        route.addSchedule(schedule1);
        route.addSchedule(schedule2);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter passenger name:");
        String name = scanner.nextLine().trim();

        System.out.println("Enter phone number:");
        String phone = scanner.nextLine().trim();

        System.out.println("Enter email address:");
        String email = scanner.nextLine().trim();

        System.out.println("Enter source city:");
        String source = scanner.nextLine().trim();

        System.out.println("Enter destination city:");
        String destination = scanner.nextLine().trim();

        System.out.println("Enter travel date (YYYY-MM-DD):");
        String travelDateInput = scanner.nextLine().trim();

        Passenger passenger = new Passenger("P001", name, phone, email);

        LocalDate searchDate;
        try {
            searchDate = LocalDate.parse(travelDateInput);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            scanner.close();
            return;
        }

       
        List<Schedule> foundSchedules = passenger.searchBus(Arrays.asList(route), source, destination, searchDate);

        System.out.println("Search results for " + source + "to" + destination + " on " + searchDate + ":");
        for (Schedule schedule : foundSchedules) {
            System.out.println(schedule);
        }

        if (foundSchedules.isEmpty()) {
            System.out.println("No buses found for the selected date. Suggest alternate dates or nearby routes.");
            scanner.close();
            return;
        }

       
        Schedule selectedSchedule = foundSchedules.get(0);
        System.out.println("Selected schedule: " + selectedSchedule);
        System.out.println("Enter seat numbers separated by commas (for example: 1A,1B):");
        String seatsLine = scanner.nextLine().trim();
        String[] selectedSeats = seatsLine.split("\\s*,\\s*");

       
        Booking booking = passenger.bookTicket(selectedSchedule, selectedSeats);
        if (booking == null) {
            System.out.println("Booking failed. Please try different seats or another schedule.");
            scanner.close();
            return;
        }

        System.out.println("Booking successful:");
        System.out.println(booking);
        System.out.println(booking.getBoardingPass());

        
        
    }
}
