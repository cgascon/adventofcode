package gascon.charles.adventofcode.common.puzzle.input.reader;

public interface PuzzleInputReader<I>
{
    I readInput(String path);
}
