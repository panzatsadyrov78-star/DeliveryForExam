
package service.serviceimpl;

import database.Database;
import models.Courier;
import service.CourierService;

import java.util.List;
import java.util.stream.Collectors;

public class CourierServiceImpl implements CourierService {

    @Override
    public String addCourier(Courier courier) {
        Database.couriers.add(courier);
        return "Courier кошулду";
    }

    @Override
    public Courier getAvailableCourier(boolean isTrue) {
        return Database.couriers.stream()
                .filter(c -> c.isAvailable() == isTrue)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Courier> getAllCouriers() {
        return Database.couriers;
    }

    @Override
    public List<Courier> getCouriersByRating(double minRating) {
        return Database.couriers.stream()
                .filter(c -> c.getRating() >= minRating)
                .sorted()
                .collect(Collectors.toList());
    }

    @Override
    public String updateCourierStatus(Long id, boolean isAvailable) {
        for (Courier c : Database.couriers) {
            if (c.getId().equals(id)) {
                c.setAvailable(isAvailable);
                return "Courier статусу өзгөрдү";
            }
        }
        return "Courier табылган жок";
    }
}
