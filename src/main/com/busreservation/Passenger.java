package com.busreservation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Passenger {
    private String passengerId;
    private String name;
    private String phone;
    private String email;

    public Passenger(String passengerId, String name, String phone, String email) {
        this.passengerId = passengerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public List<Schedule> searchBus(List<Route> routes, String source, String destination, LocalDate travelDate) {
        List<Schedule> options = new ArrayList<>();
        for (Route route : routes) {
            if (route.getSource().equalsIgnoreCase(source) && route.getDestination().equalsIgnoreCase(destination)) {
                for (Schedule schedule : route.getSchedules()) {
                    if (!schedule.isExpired() && schedule.getDepartureTime().toLocalDate().equals(travelDate)) {
                        options.add(schedule);
                    }
                }
            }
        }
        return options;
    }

    public Booking bookTicket(Schedule schedule, String[] seatNumbers) {
        LocalDate travelDate = schedule.getDepartureTime().toLocalDate();
        if (travelDate.isBefore(LocalDate.now())) {
            System.out.println("Cannot book for past dates.");
            return null;
        }
        
        if (!schedule.reserveSeats(seatNumbers)) {
            System.out.println("Selected seats are not available.");
            return null;
        }
        double totalFare = schedule.getFare() * seatNumbers.length;
        Booking booking = new Booking(generatePnr(), passengerId, schedule.getScheduleId(), seatNumbers, totalFare);
        booking.confirm();
        return booking;
    }

   

    private String generatePnr() {
        return "PNR" + passengerId;
    }

    public String getPassengerId() {
        return passengerId;
    }

    @Override
    public String toString() {
        return "Passenger{" +
                "passengerId='" + passengerId + '\'' +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
