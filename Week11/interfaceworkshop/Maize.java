package interfaceworkshop;


/**
 * Write a description of class Maze here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Maize extends Crop implements Transportable {

    public Maize(double landArea) {
        super("Maize", "Summer / Hill", landArea);
    }

    @Override
    public double calculateYield() {
        return landArea * 2.8;
    }

    @Override
    public double calculateWaterRequirement() {
        return landArea * 350000;
    }

    @Override
    public double calculateTransportCost() {
        return calculateYield() * 3000;
    }

    @Override
    public String getTransportMethod() {
        return "Porter / Mule / Small Jeep (remote villages)";
    }
}

