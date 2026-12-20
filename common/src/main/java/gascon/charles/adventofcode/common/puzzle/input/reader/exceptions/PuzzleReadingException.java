package gascon.charles.adventofcode.common.puzzle.input.reader.exceptions;

import java.io.IOException;

public class PuzzleReadingException extends RuntimeException
{
    public PuzzleReadingException(String puzzlePath, IOException e)
    {
        super("Error while reading puzzle at "+puzzlePath, e);
    }
}
