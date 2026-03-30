package main;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

public class Peek
{
    private final Random rng = new Random();
    private final boolean preventRepeats;
    private final Set<ClueCard> alreadyPeeked = new HashSet<>();


    public Peek(boolean preventRepeats)
    {
        this.preventRepeats = preventRepeats;
    }


    public Optional<ClueCard> peekAndRecord(Player peeker, Player other)
    {
        Objects.requireNonNull(peeker);
        Objects.requireNonNull(other);

        if(peeker.getLocationIndex() == other.getLocationIndex())
            return Optional.empty();

        Location loc = other.getLocationIndex();

        ArrayList<ClueCard> candidates = new ArrayList<>();

        for(ClueTypes type : ClueTypes.values())
        {
            ClueCard clue = other.getNotebook().returnNote(loc, type);

            if(clue == null)
                continue;

            if(!preventRepeats || !alreadyPeeked.contains(clue))
            {
                if(peeker.getNotebook().returnNote(loc, type) == null)
                {
                    candidates.add(clue);
                }
            }
        }

        if(candidates.isEmpty())
            return Optional.empty();

        ClueCard stolen = candidates.get(rng.nextInt(candidates.size()));

        if(preventRepeats)
            alreadyPeeked.add(stolen);

        peeker.getNotebook().addNote(stolen);

        return Optional.of(stolen);
    }
}
