package model;

import observer.RoomObserver;
import java.util.*;

public class Room {
    private int roomNumber;
    private int maxCapacity;
    private int currentOccupancy;
    private boolean isBooked;
    private String bookingTime;
    private int bookingDuration; // in minutes
    private List<RoomObserver> observers = new ArrayList<>();
    private long lastOccupiedTime; // timestamp in milliseconds

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
        this.currentOccupancy = 0;
        this.isBooked = false;
        this.lastOccupiedTime = 0;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getCurrentOccupancy() {
        return currentOccupancy;
    }

    public boolean isBooked() {
        return isBooked;
    }

    public void setMaxCapacity(int capacity) {
        this.maxCapacity = capacity;
    }

    public void attachObserver(RoomObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers() {
        for (RoomObserver obs : observers) {
            obs.update(this);
        }
    }

    // Add occupants
    public void addOccupants(int count) {
        if (count + currentOccupancy > maxCapacity) {
            System.out.println("Cannot add occupants. Exceeds max capacity.");
            return;
        }
        if (count < 2 && currentOccupancy + count >= 2) {
            System.out.println("Occupancy insufficient to mark as occupied.");
        }
        currentOccupancy += count;
        lastOccupiedTime = System.currentTimeMillis();
        System.out.println("Room " + roomNumber + " is now occupied by " + currentOccupancy + " persons.");
        notifyObservers();
    }

    // Remove occupants
    public void removeOccupants(int count) {
        currentOccupancy -= count;
        if (currentOccupancy < 0) currentOccupancy = 0;
        lastOccupiedTime = System.currentTimeMillis();
        System.out.println("Room " + roomNumber + " is now unoccupied.");
        notifyObservers();
    }

    // Book room
    public void bookRoom(String time, int duration) {
        if (isBooked) {
            System.out.println("Room " + roomNumber + " is already booked during this time. Cannot book.");
            return;
        }
        this.bookingTime = time;
        this.bookingDuration = duration;
        this.isBooked = true;
        System.out.println("Room " + roomNumber + " booked from " + time + " for " + duration + " minutes.");
    }

    // Cancel booking
    public void cancelBooking() {
        if (!isBooked) {
            System.out.println("Room " + roomNumber + " is not booked. Cannot cancel booking.");
            return;
        }
        isBooked = false;
        System.out.println("Booking for Room " + roomNumber + " cancelled successfully.");
    }

    // Print status and check auto-release
    public void printStatus() {
        long currentTime = System.currentTimeMillis();
        long idleTime = (currentTime - lastOccupiedTime) / 1000 / 60; // in minutes

        if (currentOccupancy > 0) {
            System.out.println("Room " + roomNumber + " is now occupied by " + currentOccupancy + " persons.");
        } else if (isBooked && idleTime >= 5) {
            isBooked = false;
            System.out.println("Room " + roomNumber + " is now unoccupied. Booking released. AC and lights off.");
            notifyObservers();
        } else if (isBooked) {
            System.out.println("Room " + roomNumber + " is booked but currently unoccupied.");
        } else {
            System.out.println("Room " + roomNumber + " is now unoccupied. AC and lights off.");
        }
    }
}
