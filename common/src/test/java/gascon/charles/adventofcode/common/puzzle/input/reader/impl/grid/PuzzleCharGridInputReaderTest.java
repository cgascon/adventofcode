package gascon.charles.adventofcode.common.puzzle.input.reader.impl.grid;

import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.EmptyPuzzleException;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.PuzzleNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PuzzleCharGridInputReaderTest
{
    private PuzzleCharGridInputReader reader;

    @BeforeEach
    public void beforeEach()
    {
        reader = new  PuzzleCharGridInputReader();
    }

    @Test
    public void test_constructor_invalidCharset()
    {
        assertThrows(IllegalArgumentException.class, () -> new PuzzleCharGridInputReader(null));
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
        char[][] input = reader.readInput("char_grid_input.txt");
        assertEquals(6, input.length);
        assertArrayEquals(new char[]{'A', 'B', 'C','D','E'}, input[0]);
        assertArrayEquals(new char[]{'F', 'G', 'H','I','J'}, input[1]);
        assertArrayEquals(new char[]{'K', 'L', 'M','N','O'}, input[2]);
        assertArrayEquals(new char[]{'P', 'Q', 'R','S','T'}, input[3]);
        assertArrayEquals(new char[]{'U', 'V', 'W','X','Y'}, input[4]);
        assertArrayEquals(new char[]{'Z'}, input[5]);
    }

}
