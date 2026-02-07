import database.GenerateId;
import enums.DeliveryStatus;
import enums.PackageType;
import models.Courier;
import models.Delivery;
import models.Package;
import service.CourierService;
import service.DeliveryService;
import service.PackageService;
import service.serviceimpl.CourierServiceImpl;
import service.serviceimpl.DeliveryServiceImpl;
import service.serviceimpl.PackageServiceImpl;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        PackageService packageService = new PackageServiceImpl();
        DeliveryService deliveryService = new DeliveryServiceImpl();
        CourierService courierService = new CourierServiceImpl();

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("""         
            1. Package кошуу
            2. Package type боюнча сорттоо
            3. Package weight боюнча сорттоо
            4. Delivery кошуу
            5. Delivery өчүрүү
            6. Delivery статусу боюнча алуу
            7. Delivery статусун өзгөртүү
            8. Courier кошуу
            9. Бош courier алуу
            10. Бардык courierлер
            11. Rating боюнча courierлер
            12. Courier статусун өзгөртүү
            13.get all delivery:
            """);
            System.out.println("0. Чыгуу");
            System.out.println(" ");
            System.out.print("Тандооңуз: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.println(" write id: ");
                    long id= scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Weight: ");
                    double weight = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Package type (DOCUMENT, BOX, FOOD): ");
                    PackageType type =
                            PackageType.valueOf(scanner.nextLine().toUpperCase());

                    Package aPackage = new Package(
                            GenerateId.genPackageId(),
                            weight,
                            type
                    );

                    System.out.println(packageService.createPackage(aPackage));
                }

                case 2 -> {

                    System.out.print("Package type (DOCUMENT, BOX, FOOD): ");
                    PackageType type = PackageType.valueOf(scanner.nextLine().toUpperCase());
                    System.out.println(packageService.getPackagesByType(type));
                }

                case 3 -> {
//                    System.out.println(packageService.sortPackageByWeight());

                        System.out.print(" write weight: ");
                        double weight = scanner.nextDouble();

                        System.out.println(packageService.getPackagesByMinWeight(weight));


                }

                case 4 -> {

                    System.out.println(" write id:  ");
                    long id= scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Address: ");
                    String address = scanner.nextLine();
                    System.out.print("Delivery date:  ");
                    LocalDate date = LocalDate.parse(scanner.nextLine());
                    System.out.print("Price: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Status (WAITING, INTRANSIT, DELIVERED): ");
                    DeliveryStatus status =
                            DeliveryStatus.valueOf(scanner.nextLine().toUpperCase());

                    System.out.println("Package id: ");
                    Long packageId = scanner.nextLong();

                    Package selectedPackage = null;
                    for (Package p : database.Database.packages) {
                        if (p.getId().equals(packageId)) {
                            selectedPackage = p;
                            break;
                        }
                    }

                    Delivery delivery = new Delivery(
                            GenerateId.genDeliveryId(),
                            address,
                            date,
                            price,
                            status,
                            selectedPackage
                    );

                    System.out.println(deliveryService.addDelivery(delivery));
                }

                case 5 -> {
                    System.out.print("Delivery ID: ");
                    Long id = scanner.nextLong();
                    System.out.println(deliveryService.deleteDelivery(id));
                }

                case 6 -> {
                    System.out.print("Status (WAITING, INTRANSIT, DELIVERED): ");
                    DeliveryStatus status =
                            DeliveryStatus.valueOf(scanner.next().toUpperCase());
                    System.out.println(deliveryService.getDeliveryByStatus(status));
                }

                case 7 -> {
                    System.out.print("Delivery ID: ");
                    Long id = scanner.nextLong();
                    System.out.print("New status: ");
                    DeliveryStatus status =
                            DeliveryStatus.valueOf(scanner.next().toUpperCase());
                    System.out.println(deliveryService.updateDeliveryStatus(id, status));
                }

                case 8 -> {
                    scanner.nextLine();
                    System.out.print("Full name: ");
                    String name = scanner.nextLine();

                    System.out.print("Rating: ");
                    double rating = scanner.nextDouble();

                    System.out.print("Is available? (true/false): ");
                    boolean available = scanner.nextBoolean();

                    Courier courier = new Courier(
                            GenerateId.genCourierId(),
                            name,
                            rating,
                            available
                    );

                    System.out.println(courierService.addCourier(courier));
                }

                case 9 -> {
                    System.out.println(courierService.getAvailableCourier(true));
                }

                case 10 -> {
                    System.out.println(courierService.getAllCouriers());
                }

                case 11 -> {
                    System.out.print("Minimal rating: ");
                    double rating = scanner.nextDouble();
                    System.out.println(courierService.getCouriersByRating(rating));
                }

                case 12 -> {
                    System.out.print("Courier ID: ");
                    Long id = scanner.nextLong();
                    System.out.print("Available? (true/false): ");
                    boolean available = scanner.nextBoolean();
                    System.out.println(courierService.updateCourierStatus(id, available));
                }
                case 13->{
                    System.out.println(deliveryService.getAllDelivery());


                }

                case 0 -> {
                    isRunning = false;
                    System.out.println("Программа токтоду 👋");
                }

                default -> System.out.println("Туура эмес тандоо");
            }
        }
    }
}
