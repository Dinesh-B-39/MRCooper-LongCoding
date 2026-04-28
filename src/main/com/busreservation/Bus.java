package com.busreservation;


public class Bus extends Vehicle {
    private String busNumber;
    private boolean ac;

    public Bus(String busId, String busNumber, boolean ac, int rows, int cols) {
        super(busId, rows, cols);
        this.busNumber = busNumber;
        this.ac = ac;
    }

    public String getBusId() {
        return vehicleId;
    }

    public String getBusNumber() {
        return busNumber;
    }

    public boolean isAc() {
        return ac;
    }

    public String getType() {
        return ac ? "AC" : "NON-AC";
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    @Override
    public String toString() {
        return "Bus{" +
                "busId='" + vehicleId + '\'' +
                ", busNumber='" + busNumber + '\'' +
                ", type='" + getType() + '\'' +
                ", totalSeats=" + totalSeats +
                '}';
    }
}
