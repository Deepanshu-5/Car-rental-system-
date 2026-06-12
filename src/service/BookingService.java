package service;

import dao.BookingDAO;
import dao.CarDAO;
import model.Booking;
import model.Car;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class BookingService {
    private final BookingDAO bookingDAO = new BookingDAO();
    private final CarDAO carDAO = new CarDAO();

    public boolean bookCar(int userId, int carId, LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null || startDate.isAfter(endDate)) {
            System.out.println("Invalid rental dates.");
            return false;
        }

        if (startDate.isBefore(LocalDate.now())) {
            System.out.println("Start date cannot be in the past.");
            return false;
        }

        Car car = carDAO.getCarById(carId);
        if (car == null) {
            System.out.println("Car not found.");
            return false;
        }
        if (!car.isAvailability()) {
            System.out.println("Car is not available.");
            return false;
        }

        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        double totalCost = days * car.getPricePerDay();

        Booking booking = new Booking(userId, carId, startDate, endDate, totalCost);
        boolean created = bookingDAO.createBooking(booking);
        if (created) {
            carDAO.updateAvailability(carId, false);
            System.out.println("Booking created successfully. Total cost: " + totalCost);
        }
        return created;
    }

    public List<Booking> getBookings(int userId) {
        return bookingDAO.getBookingsByUser(userId);
    }

    public List<Booking> getAllBookings() {
        return bookingDAO.getAllBookings();
    }

    public boolean cancelBooking(int bookingId) {
        Booking booking = bookingDAO.getBookingById(bookingId);
        if (booking == null) {
            return false;
        }
        boolean deleted = bookingDAO.cancelBooking(bookingId);
        if (deleted) {
            return carDAO.updateAvailability(booking.getCarId(), true);
        }
        return false;
    }
}
