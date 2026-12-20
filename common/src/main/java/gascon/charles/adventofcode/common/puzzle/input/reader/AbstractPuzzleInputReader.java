package gascon.charles.adventofcode.common.puzzle.input.reader;

import com.google.common.base.Preconditions;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.PuzzleNotFoundException;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.PuzzleReadingException;
import org.apache.commons.lang3.StringUtils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public abstract class AbstractPuzzleInputReader<T> implements PuzzleInputReader<T>
{
    private final Charset charset;

    public AbstractPuzzleInputReader(Charset charset)
    {
        Preconditions.checkArgument(charset != null);
        this.charset = charset;
    }

    public AbstractPuzzleInputReader()
    {
        this(StandardCharsets.UTF_8);
    }

    @Override
    public T readInput(String path)
    {
        Preconditions.checkArgument(StringUtils.isNotBlank(path));
        String resourcePath = "/"+path;
        try (InputStream is = readResourceAsStream(resourcePath))
        {
            if (is == null)
            {
                throw new PuzzleNotFoundException(resourcePath);
            }

            try(BufferedReader reader = new BufferedReader(new InputStreamReader(is, charset)))
            {
                return processBuffer(reader, path);
            }
        }
        catch (IOException e)
        {
            throw new PuzzleReadingException(path, e);
        }

    }

    private InputStream readResourceAsStream(String resourcePath)
    {
        return getClass().getResourceAsStream(resourcePath);
    }

    protected abstract T processBuffer(BufferedReader reader, String path);
}
