package model;

public class Car {
    private int id;
    private String model;
    private double pricePerDay;
    private boolean availability;

    public Car() {
    }

    public Car(int id, String model, double pricePerDay, boolean availability) {
        this.id = id;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.availability = availability;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    @Override
    public String toString() {
        return "Car{id=" + id + ", model='" + model + '\'' + ", pricePerDay=" + pricePerDay + ", availability=" + availability + '}';
    }
}
