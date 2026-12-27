package interfaceworkshop;


/**
 * Write a description of class FarmManagementSystem here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FarmManagementSystem {

    public static void main(String[] args) {

        Crop[] crops = {
            new Rice(1.2),
            new Wheat(0.8),
            new Maize(0.6)
        };

        for (Crop crop : crops) {
            crop.displayCropInfo();
            System.out.println("Estimated Yield: " + crop.calculateYield() + " tons");
            System.out.println("Water Requirement: " + crop.calculateWaterRequirement() + " liters");

            Transportable transport = (Transportable) crop;
            System.out.println("Transport Method: " + transport.getTransportMethod());
            System.out.println("Transport Cost: NPR " + transport.calculateTransportCost());

            System.out.println("-----------------------------------");
        }
    }
}

