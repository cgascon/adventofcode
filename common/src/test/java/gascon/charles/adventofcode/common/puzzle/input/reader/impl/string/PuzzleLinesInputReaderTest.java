package gascon.charles.adventofcode.common.puzzle.input.reader.impl.string;

import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.EmptyPuzzleException;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.PuzzleNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PuzzleLinesInputReaderTest
{
    private PuzzleLinesInputReader reader;

    @BeforeEach
    public void beforeEach()
    {
        reader = new  PuzzleLinesInputReader();
    }

    @Test
    public void test_constructor_invalidCharset()
    {
        assertThrows(IllegalArgumentException.class, () -> new PuzzleLinesInputReader(null));
    }

    @Test
    public void test_readInput_nonExistingResource()
    {
        assertThrows(PuzzleNotFoundException.class, () -> reader.readInput("nonExisting"));
    }

    @Test
    public void test_readInput_emptyResource()
    {
        assertThrows(EmptyPuzzleException.class, () -> reader.readInput("empty_input.txt"));
    }

    @Test
    public void test_readInput_validInput()
    {
        List<String> input = reader.readInput("lines_input.txt");
        assertEquals(2, input.size());
        assertEquals("This is a", input.getFirst());
        assertEquals("puzzle input", input.getLast());
    }

}
