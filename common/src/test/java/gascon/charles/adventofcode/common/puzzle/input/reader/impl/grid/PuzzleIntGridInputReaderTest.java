package gascon.charles.adventofcode.common.puzzle.input.reader.impl.grid;

import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.EmptyPuzzleException;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.PuzzleNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

public class PuzzleIntGridInputReaderTest
{
    private PuzzleIntGridInputReader reader;

    @BeforeEach
    public void beforeEach()
    {
        reader = new PuzzleIntGridInputReader();
    }


    @Test
    public void test_constructor_invalidSeparator()
    {
        assertThrows(IllegalArgumentException.class, () -> new PuzzleIntGridInputReader(null));
        assertThrows(IllegalArgumentException.class, () -> new PuzzleIntGridInputReader(""));
    }

    @Test
    public void test_readInput_nonExistingResource()
    {
        assertThrows(PuzzleNotFoundException.class, () -> reader.readInput("nonExisting"));
    }

    @Test
    public void test_readInput_emptyResource()
    {
        reader = new PuzzleIntGridInputReader("a", StandardCharsets.UTF_8);
        assertThrows(EmptyPuzzleException.class, () -> reader.readInput("empty_input.txt"));
    }

    @Test
    public void test_readInput_validInput()
    {
        int[][] input = reader.readInput("int_grid_input.txt");
        assertEquals(2, input.length);
        assertArrayEquals(new int[]{10,11,12,13,14,15}, input[0]);
        assertArrayEquals(new int[]{16,17,18,19}, input[1]);
    }

    @Test
    public void test_readInput_validInput_customSeparator()
    {
        reader = new PuzzleIntGridInputReader("XX");
        int[][] input = reader.readInput("int_grid_input_separator.txt");
        assertEquals(2, input.length);
        assertArrayEquals(new int[]{10,11,12,13,14,15}, input[0]);
        assertArrayEquals(new int[]{16,17,18,19}, input[1]);
    }

}
