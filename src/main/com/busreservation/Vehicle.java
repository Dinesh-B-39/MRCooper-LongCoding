package com.busreservation;


public class Vehicle {
    protected String vehicleId;
    protected String[][] seatMap;
    protected int totalSeats;

    public Vehicle(String vehicleId, int rows, int cols) {
        this.vehicleId = vehicleId;
        this.totalSeats = rows * cols;
        this.seatMap = new String[rows][cols];
        initializeSeatMap(rows, cols);
    }

    private void initializeSeatMap(int rows, int cols) {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                seatMap[r][c] = "EMPTY";
            }
        }
    }

    public String[][] getSeatMap() {
        return seatMap;
    }

    public int getAvailableSeat() {
        int available = 0;
        for (String[] row : seatMap) {
            for (String seat : row) {
                if ("EMPTY".equals(seat)) {
                    available++;
                }
            }
        }
        return available;
    }

    public boolean isSeatAvailable(String seatNumber) {
        for (int r = 0; r < seatMap.length; r++) {
            for (int c = 0; c < seatMap[r].length; c++) {
                if (buildSeatNumber(r, c).equals(seatNumber)) {
                    return "EMPTY".equals(seatMap[r][c]);
                }
            }
        }
        return false;
    }

    public boolean assignSeat(String seatNumber) {
        for (int r = 0; r < seatMap.length; r++) {
            for (int c = 0; c < seatMap[r].length; c++) {
                if (buildSeatNumber(r, c).equals(seatNumber) && "EMPTY".equals(seatMap[r][c])) {
                    seatMap[r][c] = "BOOKED";
                    return true;
                }
            }
        }
        return false;
    }

    private String buildSeatNumber(int row, int col) {
        return (row + 1) + String.valueOf((char) ('A' + col));
    }
}
