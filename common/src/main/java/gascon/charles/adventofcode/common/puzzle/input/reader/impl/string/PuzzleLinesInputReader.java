package gascon.charles.adventofcode.common.puzzle.input.reader.impl.string;

import gascon.charles.adventofcode.common.puzzle.input.reader.AbstractPuzzleInputReader;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.EmptyPuzzleException;

import java.io.*;
import java.nio.charset.Charset;
import java.util.List;

public class PuzzleLinesInputReader extends AbstractPuzzleInputReader<List<String>>
{
    public PuzzleLinesInputReader()
    {
        super();
    }

    public PuzzleLinesInputReader(Charset charset)
    {
        super(charset);
    }

    @Override
    protected List<String> processBuffer(BufferedReader reader, String path)
    {
        List<String> lines = reader.lines().toList();
        if(lines.isEmpty())
        {
            throw new EmptyPuzzleException(path);
        }
        else
        {
            return lines;
        }
    }
}
