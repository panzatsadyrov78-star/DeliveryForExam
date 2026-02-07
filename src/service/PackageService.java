
package service;

import enums.PackageType;
import models.Package;
import java.util.List;

public interface PackageService {
    String createPackage(Package aPackage);
    List<Package> sortPackageByType();
    List<Package> sortPackageByWeight();
    List<Package> getPackagesByType(PackageType type);
    List<Package> getPackagesByMinWeight(double minWeight);

}
