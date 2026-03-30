package main;

public class Player 
{
    private final int playerID; //ID of player, 1 or 2
    private String name; //player's name, displayed on game board
    private final Notebook notebook = new Notebook(); //player's instance of notebook is created
    private Location locationIndex; //player's current location
    //these two variables are public, being altered within the turn loop
    public int turnCount; //player's turn count
    public boolean turnPlayable; //used to apply disadvantage

    public Player(int playerID, String name, Location startLocationIndex) 
    {
        this.playerID = playerID;
        this.name = name;
        this.locationIndex = startLocationIndex;
        this.turnCount = 0;
        this.turnPlayable = true;
    }

    public int getPlayerID()
    {
        return playerID;
    }

    public String getPlayerName()
    {
        return name;
    }

    public Notebook getNotebook()
    {
        return notebook;
    }

    public Location getLocationIndex()
    {
        return locationIndex;
    }

    public void setPlayerName(String name)
    {
        this.name = name;
    }

    public void setLocationIndex(Location location) 
    {
    	this.locationIndex = location;
    }
    
    public void setTurnPlayable(boolean turn) {
    	this.turnPlayable=turn;
    }
}
