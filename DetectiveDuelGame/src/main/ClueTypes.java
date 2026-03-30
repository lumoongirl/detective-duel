package main;

public enum ClueTypes 
{
    EMISSIONS_SCAN(1, "Emissions Scan", "assets/data-reading.png"), 
    EYEWITNESS_REPORT(2, "Eyewitness Report", "assets/eye-witness-report.png"), 
    VISUAL_SURVERY(3, "Visual Survey", "assets/appearance.png");

    private ClueTypes(final int number, final String clueName, final String cardImage) 
    {
        this.number = number;
        this.clueName = clueName;
        this.cardImage = cardImage;
    }
    
    // internal state
    private final int number;
    private final String clueName;
    private final String cardImage;
    
    public int getNumber()
    {
        return number;
    }

    public String getClueName()
    {
        return clueName;
    }

    public String getCardImage()
    {
        return cardImage;
    }
}

