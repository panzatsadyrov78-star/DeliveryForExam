
package models;

public class Courier implements Comparable<Courier> {

    private Long id;
    private String fullName;
    private double rating;
    private boolean isAvailable;

    public Courier(Long id, String fullName, double rating, boolean isAvailable) {
        this.id = id;
        this.fullName = fullName;
        this.rating = rating;
        this.isAvailable = isAvailable;
    }

    public Long getId() {
        return id;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public double getRating() {
        return rating;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    @Override
    public int compareTo(Courier o) {
        return Double.compare(o.rating, this.rating);
    }

    @Override
    public String toString() {
        return "Courier{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", rating=" + rating +
                ", available=" + isAvailable +
                '}';
    }
}
