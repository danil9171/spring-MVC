package web.entity;


import java.awt.*;
import java.util.Objects;

public class Car {

    private String model;

    private int releaseYear;

    private String color;

    public Car(String model, int releaseYear, String color) {
        this.model = model;
        this.releaseYear = releaseYear;
        this.color = color;
    }

    public Car() {
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + model + '\'' +
                ", releaseYear=" + releaseYear +
                ", color=" + color +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Car car)) return false;
        return releaseYear == car.releaseYear && Objects.equals(model, car.model) && Objects.equals(color, car.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, releaseYear, color);
    }
}
