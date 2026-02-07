
package service;

import enums.DeliveryStatus;
import models.Delivery;

import java.util.List;

public interface DeliveryService {
    String addDelivery(Delivery delivery);
    String deleteDelivery(Long id);
    List<Delivery> getDeliveryByStatus(DeliveryStatus status);
    String updateDeliveryStatus(Long id, DeliveryStatus newStatus);
    List<Delivery>getAllDelivery();
}
