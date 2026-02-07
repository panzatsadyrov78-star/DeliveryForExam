
package service.serviceimpl;

import database.Database;
import enums.DeliveryStatus;
import models.Delivery;
import service.DeliveryService;

import java.util.List;
import java.util.stream.Collectors;

public class DeliveryServiceImpl implements DeliveryService {

    @Override
    public String addDelivery(Delivery delivery) {
        Database.deliveries.add(delivery);
        return "Delivery кошулду";
    }

    @Override
    public String deleteDelivery(Long id) {
        Database.deliveries.removeIf(d -> d.getId().equals(id));
        return "Delivery өчүрүлдү";
    }

    @Override
    public List<Delivery> getDeliveryByStatus(DeliveryStatus status) {
        return Database.deliveries.stream()
                .filter(d -> d.getDeliveryStatus() == status)
                .collect(Collectors.toList());
    }

    @Override
    public String updateDeliveryStatus(Long id, DeliveryStatus newStatus) {
        for (Delivery d : Database.deliveries) {
            if (d.getId().equals(id)) {
                d.setDeliveryStatus(newStatus);
                return "Статус өзгөрдү";
            }
        }
        return "Delivery табылган жок";
    }

    @Override
    public List<Delivery> getAllDelivery() {
      return Database.deliveries;
    }
}
