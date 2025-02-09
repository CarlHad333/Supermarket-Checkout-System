// Supermarket class
public class Supermarket {
    private String name;
    private double xCoordinate;
    private double yCoordinate;

    public Supermarket(String name, double xCoordinate, double yCoordinate) {
        this.name = name;
        this.xCoordinate = xCoordinate;
        this.yCoordinate = yCoordinate;
    }

    // Getters
    public double getXCoordinate() { return xCoordinate; }
    public double getYCoordinate() { return yCoordinate; }
}
