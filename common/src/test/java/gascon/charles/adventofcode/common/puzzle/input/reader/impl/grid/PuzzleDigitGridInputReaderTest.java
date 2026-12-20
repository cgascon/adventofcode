package gascon.charles.adventofcode.common.puzzle.input.reader.impl.grid;

import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.EmptyPuzzleException;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.PuzzleNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

public class PuzzleDigitGridInputReaderTest
{
    private PuzzleDigitGridInputReader reader;

    @BeforeEach
    public void beforeEach()
    {
        reader = new  PuzzleDigitGridInputReader();
    }

    @Test
    public void test_readInput_nonExistingResource()
    {
        assertThrows(PuzzleNotFoundException.class, () -> reader.readInput("nonExisting"));
    }

    @Test
    public void test_readInput_emptyResource()
    {
        reader = new PuzzleDigitGridInputReader(StandardCharsets.UTF_8);
        assertThrows(EmptyPuzzleException.class, () -> reader.readInput("empty_input.txt"));
    }

    @Test
    public void test_readInput_validInput()
    {
        int[][] input = reader.readInput("digit_grid_input.txt");
        assertEquals(2, input.length);
        assertArrayEquals(new int[]{0,1,2,3,4,5}, input[0]);
        assertArrayEquals(new int[]{6,7,8,9}, input[1]);
    }

}
