package models;

import enums.DeliveryStatus;

import java.time.LocalDate;

public class Delivery {

    private Long id;
    private String address;
    private LocalDate deliveryDate;
    private double price;
    private DeliveryStatus deliveryStatus;
    private Package aPackage;
    private Courier courier;

    public Delivery(Long id, String address, LocalDate deliveryDate,
                    double price, DeliveryStatus deliveryStatus, Package aPackage) {
        this.id = id;
        this.address = address;
        this.deliveryDate = deliveryDate;
        this.price = price;
        this.deliveryStatus = deliveryStatus;
        this.aPackage = aPackage;
    }

    public Long getId() {
        return id;
    }

    public DeliveryStatus getDeliveryStatus() {
        return deliveryStatus;
    }

    public void setDeliveryStatus(DeliveryStatus deliveryStatus) {
        this.deliveryStatus = deliveryStatus;
    }

    public void setCourier(Courier courier) {
        this.courier = courier;
    }

    public Courier getCourier() {
        return courier;
    }

    @Override
    public String toString() {
        return "\nDelivery{" +
                "id=" + id +
                ", address='" + address + '\'' +
                ", date=" + deliveryDate +
                ", price=" + price +
                ", status=" + deliveryStatus +
                ", package=" + aPackage +
                ", courier=" + courier +
                '}';
    }
}

