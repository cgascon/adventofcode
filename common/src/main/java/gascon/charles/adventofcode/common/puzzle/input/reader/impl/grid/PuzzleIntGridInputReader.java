package gascon.charles.adventofcode.common.puzzle.input.reader.impl.grid;

import com.google.common.base.Preconditions;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.EmptyPuzzleException;
import gascon.charles.adventofcode.common.puzzle.input.reader.AbstractPuzzleInputReader;

import java.io.BufferedReader;
import java.nio.charset.Charset;

public class PuzzleIntGridInputReader extends AbstractPuzzleInputReader<int[][]>
{
    private final String separator;

    public PuzzleIntGridInputReader()
    {
        this(" ");
    }

    public PuzzleIntGridInputReader(String separator)
    {
        super();
        Preconditions.checkArgument(separator != null && !separator.isEmpty());
        this.separator = separator;
    }

    public PuzzleIntGridInputReader(String separator, Charset charset)
    {
        super(charset);
        Preconditions.checkArgument(separator != null && !separator.isEmpty());
        this.separator = separator;
    }

    @Override
    protected int[][] processBuffer(BufferedReader reader, String path)
    {
        int[][] result =  reader.lines()
                                .map(s ->
                                {
                                    String[] split = s.trim().split(this.separator);
                                    int[] numbers =  new int[split.length];
                                    for (int i = 0; i < split.length; i++) {
                                        numbers[i] = Integer.parseInt(split[i]);
                                    }
                                    return numbers;
                                })
                                .toArray(int[][]::new);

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