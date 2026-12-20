package gascon.charles.adventofcode.common.puzzle.input.reader.impl.grid;

import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.EmptyPuzzleException;
import gascon.charles.adventofcode.common.puzzle.input.reader.AbstractPuzzleInputReader;

import java.io.BufferedReader;
import java.nio.charset.Charset;

public class PuzzleCharGridInputReader extends AbstractPuzzleInputReader<char[][]>
{
    public PuzzleCharGridInputReader(Charset charset)
    {
        super(charset);
    }

    public PuzzleCharGridInputReader()
    {
        super();
    }

    @Override
    protected char[][] processBuffer(BufferedReader reader, String path)
    {
        char[][] result = reader.lines().map(String::toCharArray).toArray(char[][]::new);
        if(result.length == 0)
        {
            throw new EmptyPuzzleException(path);
        }
        else
        {
            return result;
        }
    }
}
