package common.puzzle.input.reader.exceptions;

public class PuzzleNotFoundException extends RuntimeException
{
    public PuzzleNotFoundException(String path)
    {
        super("Could not find puzzle at "+path);
    }
}
