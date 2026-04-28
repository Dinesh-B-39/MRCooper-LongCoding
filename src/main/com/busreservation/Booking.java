package com.busreservation;

import java.util.Arrays;


public class Booking {
    private String pnr;
    private String passengerId;
    private String scheduleId;
    private String[] seats;
    private double fare;
    private String status;
    private String boardingPass;

    public Booking(String pnr, String passengerId, String scheduleId, String[] seats, double fare) {
        this.pnr = pnr;
        this.passengerId = passengerId;
        this.scheduleId = scheduleId;
        this.seats = seats;
        this.fare = fare;
        this.status = "PENDING";
    }

    public void confirm() {
        this.status = "CONFIRMED";
        this.boardingPass = generateBoardingPass();
    }

 

    public String generateBoardingPass() {
        return "BOARDING PASS:\nPNR=" + pnr + "\nSchedule=" + scheduleId + "\nSeats=" + Arrays.toString(seats);
    }

    public String getPnr() {
        return pnr;
    }

    public String getPassengerId() {
        return passengerId;
    }

    public String getScheduleId() {
        return scheduleId;
    }

    public String[] getSeats() {
        return seats;
    }

    public double getFare() {
        return fare;
    }

    public String getStatus() {
        return status;
    }

    public String getBoardingPass() {
        return boardingPass;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "pnr='" + pnr + '\'' +
                ", passengerId='" + passengerId + '\'' +
                ", scheduleId='" + scheduleId + '\'' +
                ", seats=" + Arrays.toString(seats) +
                ", fare=" + fare +
                ", status='" + status + '\'' +
                '}';
    }
}
