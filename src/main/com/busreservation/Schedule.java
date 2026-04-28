package com.busreservation;

import java.time.LocalDateTime;

public class Schedule {
    private String scheduleId;
    private Bus bus;
    private Route route;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double fare;
    private int availableSeats;

    public Schedule(String scheduleId, Bus bus, Route route, LocalDateTime departureTime, LocalDateTime arrivalTime) {
        this.scheduleId = scheduleId;
        this.bus = bus;
        this.route = route;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.fare = route.getFare(bus.isAc());
        this.availableSeats = bus.getAvailableSeat();
    }

    public int getAvailability() {
        return availableSeats;
    }

    public boolean hold(int seats) {
        if (seats <= 0 || seats > availableSeats) {
            return false;
        }
        availableSeats -= seats;
        return true;
    }

    public boolean reserveSeats(String[] seatNumbers) {
        if (seatNumbers == null || seatNumbers.length == 0 || seatNumbers.length > availableSeats) {
            return false;
        }
        for (String seat : seatNumbers) {
            if (!bus.isSeatAvailable(seat)) {
                return false;
            }
        }
        for (String seat : seatNumbers) {
            bus.assignSeat(seat);
        }
        availableSeats -= seatNumbers.length;
        return true;
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(departureTime);
    }

    public String getScheduleId() {
        return scheduleId;
    }

    public Bus getBus() {
        return bus;
    }

    public Route getRoute() {
        return route;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public double getFare() {
        return fare;
    }

    @Override
    public String toString() {
        return "Schedule{" +
                "scheduleId='" + scheduleId + '\'' +
                ", bus=" + bus.getBusNumber() +
                ", route=" + route.getSource() + "->" + route.getDestination() +
                ", departureTime=" + departureTime +
                ", arrivalTime=" + arrivalTime +
                ", fare=" + fare +
                ", availableSeats=" + availableSeats +
                '}';
    }
}
