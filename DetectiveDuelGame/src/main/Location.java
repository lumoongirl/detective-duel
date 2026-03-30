package main;

public enum Location 
{
    POWERPLANT(1, "Powerplant", "assets/power-plant.png"), 
    RESIDENTIAL_AREA(2, "Residential Area", "assets/residential-area.png"), 
    FOREST(3, "Forest", "assets/forest.png"), 
    RIVER(4, "River", "assets/river.png"), 
    FACTORY(5, "Factory", "assets/factory.png"), 
    RECYCLING_FACILITY(6, "Recycling Facility", "assets/recycling-centre.png");

    private Location(int locationID, String locationName, String backgroundImg) 
    {
        this.locationID = locationID;
        this.locationName = locationName;
        this.backgroundImg = backgroundImg;
    }
    
    // internal state
   
    private final int locationID; //make sure for no confusion w ID and index
    private final String locationName; //location's name within game
    private final String backgroundImg; //location's image within the display panel

    public int getLocationID()
    {
        return locationID;
    }

    public String getLocationName()
    {
        return locationName;
    }

    //check for local path vs relative path
    public String getBackgroundImg()
    {
        return backgroundImg;
    }

}
