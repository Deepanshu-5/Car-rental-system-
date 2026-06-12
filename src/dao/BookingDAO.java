package dao;

import model.Booking;
import util.DBConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    public boolean createBooking(Booking booking) {
        String sql = "INSERT INTO bookings (user_id, car_id, start_date, end_date, total_cost) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, booking.getUserId());
            statement.setInt(2, booking.getCarId());
            statement.setDate(3, Date.valueOf(booking.getStartDate()));
            statement.setDate(4, Date.valueOf(booking.getEndDate()));
            statement.setDouble(5, booking.getTotalCost());
            return statement.executeUpdate() == 1;
        } catch (SQLException e) {
            System.err.println("Error creating booking: " + e.getMessage());
            return false;
        }
    }

    public List<Booking> getBookingsByUser(int userId) {
        String sql = "SELECT id, user_id, car_id, start_date, end_date, total_cost FROM bookings WHERE user_id = ?";
        List<Booking> bookings = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    bookings.add(mapBooking(result));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching bookings: " + e.getMessage());
        }
        return bookings;
    }

    public List<Booking> getAllBookings() {
        String sql = "SELECT id, user_id, car_id, start_date, end_date, total_cost FROM bookings";
        List<Booking> bookings = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                bookings.add(mapBooking(result));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching all bookings: " + e.getMessage());
        }
        return bookings;
    }

    public Booking getBookingById(int bookingId) {
        String sql = "SELECT id, user_id, car_id, start_date, end_date, total_cost FROM bookings WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, bookingId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return mapBooking(result);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching booking by ID: " + e.getMessage());
        }
        return null;
    }

    public boolean cancelBooking(int bookingId) {
        String sql = "DELETE FROM bookings WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, bookingId);
            return statement.executeUpdate() == 1;
        } catch (SQLException e) {
            System.err.println("Error cancelling booking: " + e.getMessage());
            return false;
        }
    }

    private Booking mapBooking(ResultSet result) throws SQLException {
        return new Booking(
                result.getInt("id"),
                result.getInt("user_id"),
                result.getInt("car_id"),
                result.getDate("start_date").toLocalDate(),
                result.getDate("end_date").toLocalDate(),
                result.getDouble("total_cost")
        );
    }
}
