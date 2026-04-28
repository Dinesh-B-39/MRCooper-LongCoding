package com.busreservation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Route {
    private String routeId;
    private String source;
    private String destination;
    private List<String> stops;
    private double distanceKm;
    private double durationHrs;
    private List<Schedule> schedules = new ArrayList<>();

    public Route(String routeId, String source, String destination, String[] stops, double distanceKm, double durationHrs) {
        this.routeId = routeId;
        this.source = source;
        this.destination = destination;
        this.stops = Arrays.asList(stops);
        this.distanceKm = distanceKm;
        this.durationHrs = durationHrs;
    }

    public double getFare(boolean acBus) {
        double baseFare = distanceKm * 5.0;
        if (acBus) {
            return baseFare * 1.2; 
        }
        return baseFare;
    }

    public List<Schedule> getSchedules() {
        return schedules;
    }

    public void addSchedule(Schedule schedule) {
        schedules.add(schedule);
    }

    public String getRouteId() {
        return routeId;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public double getDurationHrs() {
        return durationHrs;
    }

    @Override
    public String toString() {
        return "Route:" +
                "routeId='" + routeId + '\'' +
                ", source='" + source + '\'' +
                ", destination='" + destination + '\'' +
                ", stops=" + stops +
                ", distanceKm=" + distanceKm +
                ", durationHrs=" + durationHrs
                ;
    }
}
