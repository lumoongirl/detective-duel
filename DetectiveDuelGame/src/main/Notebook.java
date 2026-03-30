package main;

public class Notebook 
{
    //creates array with space for all possible clues in the game
    private final ClueCard[][] notes = new ClueCard[Location.values().length][ClueTypes.values().length];

    //enters clue at correct location using its clue type and location
    public void addNote(ClueCard clue) 
    {
        notes[clue.getCardLocation().getLocationID()-1][clue.getClueType().getNumber()-1] = clue;
    }

    public String[] displayNotebook()
    {
        String[] notebook = new String[6];
        int pageCount = 0;
        String page;
        for (int i = 0; i < Location.values().length; i++) 
        {
            page =  "";
            Boolean printed = false;
            for (int j = 0; j < ClueTypes.values().length; j++)
            {
                if (notes[i][j] != null) 
                {
                    if (!printed)
                    {
                        page  += "<br> <span style='font-size:20px'>" + Location.values()[i].getLocationName() + " clues: " + "</span> <br><br>";
                        printed = true;
                    }
                    page += "<span style='font-size:17px'>" + "    [" + ClueTypes.values()[j].getClueName() + "]" + "</span> <br>";
                    page += "    - " + notes[i][j].getText() + "<br>";
                }
            }
            if (printed)
            {
                page += "<br><br>";
                notebook[pageCount] = page;
                pageCount++;
            }
        }
        return notebook;
    }

    public ClueCard returnNote(Location location, ClueTypes cluetype)
    {
        if(notes[location.getLocationID()-1][cluetype.getNumber()-1] == null)
        {
            return null;
        }
        return notes[location.getLocationID()-1][cluetype.getNumber()-1];
    }
}
