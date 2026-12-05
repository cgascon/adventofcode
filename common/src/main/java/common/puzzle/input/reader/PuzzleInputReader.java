package common.puzzle.input.reader;

public interface PuzzleInputReader<I>
{
    I readInput(String path);
}
