package common.structures.grid;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class GridPositionTest
{
    @Test
    public void test_north()
    {
        assertEquals(new GridPosition(0,0),new GridPosition(1,0).north());
    }

    @Test
    public void test_south()
    {
        assertEquals(new GridPosition(2,0),new GridPosition(1,0).south());
    }

    @Test
    public void test_east()
    {
        assertEquals(new GridPosition(1,1),new GridPosition(1,0).east());
    }

    @Test
    public void test_west()
    {
        assertEquals(new GridPosition(1,0),new GridPosition(1,1).west());
    }

    @Test
    public void test_northEast()
    {
        assertEquals(new GridPosition(0,1), new GridPosition(1,0).northEast());
    }

    @Test
    public void test_northWest()
    {
        assertEquals(new GridPosition(0,0), new GridPosition(1,1).northWest());
    }

    @Test
    public void test_southWest()
    {
        assertEquals(new GridPosition(1,0), new GridPosition(0,1).southWest());
    }

    @Test
    public void test_southEast()
    {
        assertEquals(new GridPosition(1,1), new GridPosition(0,0).southEast());
    }

    @Test
    public void test_toString()
    {
        assertEquals("[3,4]", new GridPosition(3, 4).toString());
    }

    @Test
    public void test_equals()
    {
        GridPosition pos1 = new GridPosition(3,4);
        GridPosition same = new GridPosition(3,4);
        GridPosition diffRow =  new GridPosition(4,4);
        GridPosition diffCol = new GridPosition(3,3);
        GridPosition diffRowCol = new GridPosition(4,3);

        assertEquals(pos1,pos1);
        assertEquals(pos1,same);
        assertNotEquals(pos1,diffRow);
        assertNotEquals(pos1,diffCol);
        assertNotEquals(pos1,diffRowCol);

        //noinspection EqualsBetweenInconvertibleTypes,SimplifiableAssertion
        assertFalse(pos1.equals(""));
        //noinspection ConstantValue,SimplifiableAssertion
        assertFalse(pos1.equals(null));
    }

    @Test
    public void test_hashCode()
    {
        GridPosition pos1 = new GridPosition(3,4);
        GridPosition same = new GridPosition(3,4);
        GridPosition diffRow =  new GridPosition(4,4);
        GridPosition diffCol = new GridPosition(3,3);
        GridPosition diffRowCol = new GridPosition(4,3);

        Map<GridPosition,Integer> map = new HashMap<>();
        map.put(pos1,1);
        map.put(same,2);
        map.put(diffRow,3);
        map.put(diffCol,4);
        map.put(diffRowCol,5);

        assertEquals(4, map.size());
        assertTrue(map.containsKey(same));
        assertEquals(2, map.get(same));
        assertTrue(map.containsKey(diffRow));
        assertTrue(map.containsKey(diffCol));
        assertTrue(map.containsKey(diffRowCol));
    }

    @Test
    public void test_isValid()
    {
        assertTrue(new GridPosition(1,1).isValid(2,2)); //Bottom right corner
        assertFalse(new GridPosition(1,1).isValid(1,2)); //Too low
        assertFalse(new GridPosition(1,1).isValid(2,1)); //Too far right
        assertFalse(new GridPosition(-1,1).isValid(1,1)); //Too high
        assertFalse(new GridPosition(0,-1).isValid(1,1)); //Too left
    }

    @Test
    public void test_isValid_invalidRowsArgument()
    {
        assertThrows(IllegalArgumentException.class, () -> new GridPosition(0,0).isValid(0,1));
        assertThrows(IllegalArgumentException.class, () -> new GridPosition(0,0).isValid(-1,1));
    }

    @Test
    public void test_isValid_invalidColsArgument()
    {
        assertThrows(IllegalArgumentException.class, () -> new GridPosition(0,0).isValid(1,0));
        assertThrows(IllegalArgumentException.class, () -> new GridPosition(0,0).isValid(1,-1));
    }
}