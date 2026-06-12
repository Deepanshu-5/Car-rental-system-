package main;

import model.Booking;
import model.Car;
import model.User;
import service.BookingService;
import service.CarService;
import service.UserService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class CarRentalApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final UserService userService = new UserService();
    private static final CarService carService = new CarService();
    private static final BookingService bookingService = new BookingService();

    private static final String ADMIN_EMAIL = "admin@admin.gmail";
    private static final String ADMIN_PASSWORD = "admin123";

    public static void main(String[] args) {
        System.out.println("Welcome to the Car Rental System");
        while (true) {
            System.out.println("\nMain Menu");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Admin Login");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            String option = scanner.nextLine().trim();

            switch (option) {
                case "1" -> registerUser();
                case "2" -> userLogin();
                case "3" -> adminLogin();
                case "0" -> {
                    System.out.println("Thank you for using the system. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }

    private static void registerUser() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        if (userService.register(name, email, password)) {
            System.out.println("Registration successful. You can now log in.");
        } else {
            System.out.println("Registration failed. Please try again.");
        }
    }

    private static void userLogin() {
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        User user = userService.login(email, password);
        if (user == null) {
            System.out.println("Login failed. Check email and password.");
            return;
        }

        System.out.println("Welcome, " + user.getName() + "!");
        userMenu(user);
    }

    private static void adminLogin() {
        System.out.print("Enter admin email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter admin password: ");
        String password = scanner.nextLine().trim();

        if (ADMIN_EMAIL.equals(email) && ADMIN_PASSWORD.equals(password)) {
            System.out.println("Admin login successful.");
            adminMenu();
        } else {
            System.out.println("Invalid admin credentials.");
        }
    }

    private static void userMenu(User user) {
        while (true) {
            System.out.println("\nUser Menu");
            System.out.println("1. View available cars");
            System.out.println("2. Book a car");
            System.out.println("3. View my bookings");
            System.out.println("4. Cancel a booking");
            System.out.println("0. Logout");
            System.out.print("Choose an option: ");
            String option = scanner.nextLine().trim();

            switch (option) {
                case "1" -> listAvailableCars();
                case "2" -> bookCar(user.getId());
                case "3" -> viewBookings(user.getId());
                case "4" -> cancelBooking(user.getId());
                case "0" -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\nAdmin Menu");
            System.out.println("1. View all cars");
            System.out.println("2. View all bookings");
            System.out.println("0. Logout");
            System.out.print("Choose an option: ");
            String option = scanner.nextLine().trim();

            switch (option) {
                case "1" -> listAllCars();
                case "2" -> listAllBookings();
                case "0" -> {
                    System.out.println("Admin logout.");
                    return;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }

    private static void listAvailableCars() {
        List<Car> cars = carService.listAvailableCars();
        if (cars.isEmpty()) {
            System.out.println("No available cars found.");
            return;
        }
        System.out.println("Available cars:");
        cars.forEach(car -> System.out.println(car.getId() + ". " + car.getModel() + " - $" + car.getPricePerDay() + " per day"));
    }

    private static void listAllCars() {
        List<Car> cars = carService.listAllCars();
        if (cars.isEmpty()) {
            System.out.println("No cars in the system.");
            return;
        }
        System.out.println("All cars:");
        cars.forEach(car -> System.out.println(car.getId() + ". " + car.getModel() + " - $" + car.getPricePerDay() + " per day - available=" + car.isAvailability()));
    }

    private static void bookCar(int userId) {
        listAvailableCars();
        System.out.print("Enter car ID to book: ");
        int carId = Integer.parseInt(scanner.nextLine().trim());
        LocalDate startDate = readDateInput("Enter start date (YYYY-MM-DD): ");
        if (startDate == null) {
            return;
        }
        LocalDate endDate = readDateInput("Enter end date (YYYY-MM-DD): ");
        if (endDate == null) {
            return;
        }

        bookingService.bookCar(userId, carId, startDate, endDate);
    }

    private static void viewBookings(int userId) {
        List<Booking> bookings = bookingService.getBookings(userId);
        if (bookings.isEmpty()) {
            System.out.println("No bookings found for your account.");
            return;
        }
        System.out.println("Your bookings:");
        bookings.forEach(booking -> System.out.println(booking));
    }

    private static void listAllBookings() {
        List<Booking> bookings = bookingService.getAllBookings();
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        System.out.println("All bookings:");
        bookings.forEach(booking -> System.out.println(booking));
    }

    private static void cancelBooking(int userId) {
        viewBookings(userId);
        System.out.print("Enter booking ID to cancel: ");
        try {
            int bookingId = Integer.parseInt(scanner.nextLine().trim());
            boolean cancelled = bookingService.cancelBooking(bookingId);
            if (cancelled) {
                System.out.println("Booking cancelled successfully.");
            } else {
                System.out.println("Could not cancel booking. Please check the booking ID.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid booking ID.");
        }
    }

    private static LocalDate readDateInput(String prompt) {
        System.out.print(prompt);
        try {
            return LocalDate.parse(scanner.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Invalid date format. Use YYYY-MM-DD.");
            return null;
        }
    }
}
