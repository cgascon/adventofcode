package gascon.charles.adventofcode.common.puzzle.input.reader.impl.grid;

import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.EmptyPuzzleException;
import gascon.charles.adventofcode.common.puzzle.input.reader.AbstractPuzzleInputReader;

import java.io.BufferedReader;
import java.nio.charset.Charset;

public class PuzzleDigitGridInputReader extends AbstractPuzzleInputReader<int[][]>
{
    public PuzzleDigitGridInputReader(Charset charset)
    {
        super(charset);
    }

    public PuzzleDigitGridInputReader()
    {
        super();
    }

    @Override
    protected int[][] processBuffer(BufferedReader reader, String path)
    {
        int[][] result =  reader.lines()
                .map(String::toCharArray)
                .map(chars ->
                {
                    int[] ints = new int[chars.length];
                    for (int i = 0; i < chars.length; i++) {
                        ints[i] = chars[i] - '0';
                    }
                    return ints;
                })
                .toArray(int[][]::new);

        if(result.length == 0)
        {
            throw new EmptyPuzzleException(path);
        }

        return result;
    }
}
