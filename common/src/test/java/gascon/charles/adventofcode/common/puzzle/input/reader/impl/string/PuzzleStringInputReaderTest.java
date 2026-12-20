package gascon.charles.adventofcode.common.puzzle.input.reader.impl.string;

import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.EmptyPuzzleException;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.PuzzleNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PuzzleStringInputReaderTest
{
    private PuzzleStringInputReader reader;

    @BeforeEach
    public void beforeEach()
    {
        reader = new  PuzzleStringInputReader();
    }

    @Test
    public void test_constructor_invalidCharset()
    {
        assertThrows(IllegalArgumentException.class, () -> new PuzzleStringInputReader(null));
    }

    @Test
    public void test_readInput_nonExistingResource()
    {
        assertThrows(PuzzleNotFoundException.class, () -> reader.readInput("nonExisting"));
    }

    @Test
    public void test_readInput_emptyResource()
    {
        reader = new PuzzleStringInputReader(StandardCharsets.UTF_8);
        assertThrows(EmptyPuzzleException.class, () -> reader.readInput("empty_input.txt"));
    }

    @Test
    public void test_readInput_validInput()
    {
        String input = reader.readInput("string_input.txt");
        assertEquals("This is a puzzle input", input);
    }

}
