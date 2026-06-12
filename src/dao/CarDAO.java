package dao;

import model.Car;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CarDAO {

    public List<Car> getAvailableCars() {
        String sql = "SELECT id, model, price_per_day, availability FROM cars WHERE availability = TRUE";
        List<Car> cars = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                cars.add(mapCar(result));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching available cars: " + e.getMessage());
        }
        return cars;
    }

    public Car getCarById(int carId) {
        String sql = "SELECT id, model, price_per_day, availability FROM cars WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, carId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return mapCar(result);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error fetching car: " + e.getMessage());
        }
        return null;
    }

    public boolean updateAvailability(int carId, boolean available) {
        String sql = "UPDATE cars SET availability = ? WHERE id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBoolean(1, available);
            statement.setInt(2, carId);
            return statement.executeUpdate() == 1;
        } catch (SQLException e) {
            System.err.println("Error updating car availability: " + e.getMessage());
            return false;
        }
    }

    public List<Car> getAllCars() {
        String sql = "SELECT id, model, price_per_day, availability FROM cars";
        List<Car> cars = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                cars.add(mapCar(result));
            }
        } catch (SQLException e) {
            System.err.println("Error fetching cars: " + e.getMessage());
        }
        return cars;
    }

    private Car mapCar(ResultSet result) throws SQLException {
        return new Car(
                result.getInt("id"),
                result.getString("model"),
                result.getDouble("price_per_day"),
                result.getBoolean("availability")
        );
    }
}
