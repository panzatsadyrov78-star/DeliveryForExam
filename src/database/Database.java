
package database;

import models.Courier;
import models.Delivery;
import models.Package;

import java.util.ArrayList;
import java.util.List;

public class Database {
    public static List<Delivery> deliveries = new ArrayList<>();
    public static List<Courier> couriers = new ArrayList<>();
    public static List<Package> packages = new ArrayList<>();
}
