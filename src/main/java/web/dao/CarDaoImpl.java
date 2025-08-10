package web.dao;

import org.springframework.stereotype.Repository;
import web.entity.Car;

import java.awt.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class CarDaoImpl implements CarDao {

    private final List<Car> cars = new ArrayList<>(
            Arrays.asList(
                new Car("BMV-4", 2015, "Blue"),
                new Car("Audi-A5", 2011, "White"),
                new Car("Tesla Model 3", 2021, "Black"),
                new Car("Toyota Camry", 2024, "White"),
                new Car("Audi-A4", 2016, "Black")
            )
    );

    @Override
    public List<Car> getCars(int count) {
        return cars.subList(0, count);
    }

    @Override
    public List<Car> getCars() {
        return cars;
    }
}
