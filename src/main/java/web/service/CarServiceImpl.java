package web.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import web.dao.CarDaoImpl;
import web.entity.Car;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final CarDaoImpl carDao;

    @Autowired
    public CarServiceImpl(CarDaoImpl carDao) {
        this.carDao = carDao;
    }

    @Override
    public List<Car> getCars(Integer count) {
        if (count == null || count >= 5) {
            return carDao.getCars();
        }
        return carDao.getCars(count);
    }

    @Override
    public List<Car> getCars() {
        return carDao.getCars();
    }
}
