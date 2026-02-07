
package service.serviceimpl;

import database.Database;
import enums.PackageType;
import models.Package;
import service.PackageService;

import java.util.Collections;
import java.util.List;

public class PackageServiceImpl implements PackageService {

    @Override
    public String createPackage(Package aPackage) {
        Database.packages.add(aPackage);
        return "Package кошулду";
    }

    @Override
    public List<Package> sortPackageByType() {
        Database.packages.sort(
                (p1, p2) -> p1.getPackageType().compareTo(p2.getPackageType())
        );
        return Database.packages;
    }

    @Override
    public List<Package> sortPackageByWeight() {
        Collections.sort(Database.packages);
        return Database.packages;

    }
    @Override
    public List<Package> getPackagesByType(PackageType type) {
        return database.Database.packages.stream()
                .filter(p -> p.getPackageType() == type)
                .sorted((p1, p2) ->
                        p1.getPackageType().compareTo(p2.getPackageType()))
                .toList();
    }
    @Override
    public List<Package> getPackagesByMinWeight(double minWeight) {
        return database.Database.packages.stream()
                .filter(p -> p.getWeight() >= minWeight)
                .sorted() // Comparable → weight
                .toList();
    }



}
