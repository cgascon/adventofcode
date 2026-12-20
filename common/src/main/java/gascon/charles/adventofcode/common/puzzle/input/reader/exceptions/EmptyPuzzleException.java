package gascon.charles.adventofcode.common.puzzle.input.reader.exceptions;

public class EmptyPuzzleException extends RuntimeException
{
    public EmptyPuzzleException(String path)
    {
        super("Error while reading puzzle at "+path+". It is unexpectedly empty.");
    }
}
