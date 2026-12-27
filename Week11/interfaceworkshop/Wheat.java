package interfaceworkshop;


/**
 * Write a description of class Wheat here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Wheat extends Crop implements Transportable {

    public Wheat(double landArea) {
        super("Wheat", "Winter", landArea);
    }

    @Override
    public double calculateYield() {
        return landArea * 3.2;
    }

    @Override
    public double calculateWaterRequirement() {
        return landArea * 600000;
    }

    @Override
    public double calculateTransportCost() {
        return calculateYield() * 2000;
    }

    @Override
    public String getTransportMethod() {
        return "Pickup Truck";
    }
}
