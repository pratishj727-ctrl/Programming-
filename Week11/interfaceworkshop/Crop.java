package interfaceworkshop;


/**
 * Write a description of class Crop here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public abstract class Crop
{
    String cropName;
    String season;
    double landArea;
    
    abstract double calculateYield();
    abstract double calculateWaterRequirement();
    public Crop(String cropName, String season, double landArea)
    {
        this.cropName = cropName;
        this.season = season;
        this.landArea = landArea;
    }
    void displayCropInfo()
    {
        System.out.println("Yield: " + cropName);
        System.out.println("Water Requirement: " + season);
        System.out.println("Land Area: "+ landArea);
    }
}