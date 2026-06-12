package model;

import java.time.LocalDate;

public class Booking {
    private int id;
    private int userId;
    private int carId;
    private LocalDate startDate;
    private LocalDate endDate;
    private double totalCost;

    public Booking() {
    }

    public Booking(int userId, int carId, LocalDate startDate, LocalDate endDate, double totalCost) {
        this.userId = userId;
        this.carId = carId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalCost = totalCost;
    }

    public Booking(int id, int userId, int carId, LocalDate startDate, LocalDate endDate, double totalCost) {
        this.id = id;
        this.userId = userId;
        this.carId = carId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalCost = totalCost;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    @Override
    public String toString() {
        return "Booking{id=" + id + ", userId=" + userId + ", carId=" + carId + ", startDate=" + startDate + ", endDate=" + endDate + ", totalCost=" + totalCost + '}';
    }
}
