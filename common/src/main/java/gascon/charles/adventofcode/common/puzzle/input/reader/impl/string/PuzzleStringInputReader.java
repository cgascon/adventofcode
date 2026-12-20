package gascon.charles.adventofcode.common.puzzle.input.reader.impl.string;

import com.google.common.base.Preconditions;
import gascon.charles.adventofcode.common.puzzle.input.reader.PuzzleInputReader;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.EmptyPuzzleException;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.PuzzleNotFoundException;
import gascon.charles.adventofcode.common.puzzle.input.reader.exceptions.PuzzleReadingException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class PuzzleStringInputReader implements PuzzleInputReader<String>
{
    private final Charset charset;

    public PuzzleStringInputReader(Charset charset)
    {
        Preconditions.checkArgument(charset != null);
        this.charset = charset;
    }

    public PuzzleStringInputReader()
    {
        this(StandardCharsets.UTF_8);
    }

    @Override
    public String readInput(String path)
    {
        // Leading slash '/' searches from the root of src/main/resources
        try (InputStream is = getClass().getResourceAsStream("/" + path)) {
            if (is == null) {
                throw new PuzzleNotFoundException(path);
            }
            String result = new String(is.readAllBytes(), charset);
            if(result.isEmpty())
            {
               throw new EmptyPuzzleException(path);
            }
            else
            {
                return result;
            }
        }
        catch (IOException e)
        {
            throw new PuzzleReadingException(path, e);
        }
    }
}
