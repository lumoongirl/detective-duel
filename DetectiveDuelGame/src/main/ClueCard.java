package main;

public class ClueCard
{
    private Location cardLocation; //location the card relates to
    private ClueTypes clueType; //card's "type" of clue (enum)
    private boolean isTrue; //card having a suspicious/non suspicious statement, unsure if needed?
    private String text; //card's display text, dialogue, monolouge or reading

    public ClueCard(Location cardLocation, ClueTypes clueType, 
    boolean isTrue, String text)
    {
        this.cardLocation = cardLocation;
        this.clueType = clueType;
        this.isTrue = isTrue;
        this.text = text;
    }

	//GETTERS
	public ClueTypes getClueType() {
		return this.clueType;
	}
	public Location getCardLocation() {
		return this.cardLocation;
	}
	public String getText()
	{
		return this.text;
	}

}
