package common.structures.grid;

import com.google.common.base.Preconditions;

public class GridUtil
{
    public static GridQuadrant getGridQuadrant(int nbRows, int nbCols, int row, int col)
    {
        Preconditions.checkArgument(nbRows >= 1);
        Preconditions.checkArgument(nbCols >= 1);
        Preconditions.checkArgument(new GridPosition(row, col).isValid(nbRows, nbCols));

        if(nbRows %2 != 0 && row == nbRows / 2)
        {
            return null;
        }

        if(nbCols % 2 != 0 && col == nbCols / 2)
        {
            return null;
        }

        if(row < nbRows/2)
        {
            return col < nbCols/2 ?  GridQuadrant.TOP_LEFT : GridQuadrant.TOP_RIGHT;
        }
        else
        {
            return col < nbCols/2 ? GridQuadrant.BOTTOM_LEFT : GridQuadrant.BOTTOM_RIGHT;
        }
    }
}
