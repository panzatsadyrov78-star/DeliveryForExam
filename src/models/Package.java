
package models;

import enums.PackageType;

public class Package implements Comparable<Package> {

    private Long id;
    private double weight;
    private PackageType packageType;

    public Package(Long id, double weight, PackageType packageType) {
        this.id = id;
        this.weight = weight;
        this.packageType = packageType;
    }

    public Long getId() {
        return id;
    }

    public double getWeight() {
        return weight;
    }

    public PackageType getPackageType() {
        return packageType;
    }

    @Override
    public int compareTo(Package o) {
        return Double.compare(this.weight, o.weight);
    }

    @Override
    public String toString() {
        return "Package{" +
                "id=" + id +
                ", weight=" + weight +
                ", type=" + packageType +
                '}';
    }
}
