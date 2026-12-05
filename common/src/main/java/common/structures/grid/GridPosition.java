package common.structures.grid;

import com.google.common.base.Preconditions;

import java.util.Objects;

public class GridPosition
{
    public int row;
    public int col;

    public GridPosition(int initialRow, int initialCol)
    {
        this.row = initialRow;
        this.col = initialCol;
    }

    public GridPosition north()
    {
        return new GridPosition(row - 1, col);
    }

    public GridPosition northEast()
    {
        return new GridPosition(row - 1, col + 1);
    }

    public GridPosition northWest()
    {
        return new GridPosition(row - 1, col - 1);
    }

    public GridPosition east()
    {
        return new GridPosition(row, col+1);
    }

    public GridPosition south()
    {
        return new GridPosition(row + 1, col);
    }

    public GridPosition southEast()
    {
        return new GridPosition(row + 1, col + 1);
    }

    public GridPosition southWest()
    {
        return new GridPosition(row + 1, col - 1);
    }

    public GridPosition west()
    {
        return new GridPosition(row, col-1);
    }

    @Override
    public boolean equals(Object o)
    {
        if (o == null || getClass() != o.getClass()) return false;
        GridPosition that = (GridPosition) o;
        return row == that.row && col == that.col;
    }

    @Override
    public String toString()
    {
        return "[" + row +"," + col +']';
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(row, col);
    }

    public boolean isValid(int gridRows, int gridColumns)
    {
        Preconditions.checkArgument(gridRows >= 1);
        Preconditions.checkArgument(gridColumns >= 1);
        return row >= 0 && col >= 0 &&  row < gridRows && col < gridColumns;
    }
}
