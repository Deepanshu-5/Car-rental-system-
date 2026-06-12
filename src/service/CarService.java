package service;

import dao.CarDAO;
import model.Car;

import java.util.List;

public class CarService {
    private final CarDAO carDAO = new CarDAO();

    public List<Car> listAvailableCars() {
        return carDAO.getAvailableCars();
    }

    public Car getCar(int carId) {
        return carDAO.getCarById(carId);
    }

    public boolean updateAvailability(int carId, boolean available) {
        return carDAO.updateAvailability(carId, available);
    }

    public List<Car> listAllCars() {
        return carDAO.getAllCars();
    }
}
