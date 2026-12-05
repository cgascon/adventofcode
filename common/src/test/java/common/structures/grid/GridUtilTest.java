package common.structures.grid;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GridUtilTest
{

    @Test
    public void test_getGridQuadrant_2x2()
    {
        assertEquals(GridQuadrant.TOP_LEFT, GridUtil.getGridQuadrant(2,2, 0, 0));
        assertEquals(GridQuadrant.TOP_RIGHT, GridUtil.getGridQuadrant(2,2, 0, 1));
        assertEquals(GridQuadrant.BOTTOM_LEFT, GridUtil.getGridQuadrant(2,2, 1, 0));
        assertEquals(GridQuadrant.BOTTOM_RIGHT, GridUtil.getGridQuadrant(2,2, 1, 1));
    }

    @Test
    public void test_getGridQuadrant_3x3()
    {
        // TL - TR
        // -  - -
        // BL - BR
        assertEquals(GridQuadrant.TOP_LEFT, GridUtil.getGridQuadrant(3,3, 0, 0));
        assertNull(GridUtil.getGridQuadrant(3,3, 0, 1));
        assertEquals(GridQuadrant.TOP_RIGHT, GridUtil.getGridQuadrant(3,3, 0, 2));
        assertNull(GridUtil.getGridQuadrant(3,3, 1, 0));
        assertNull(GridUtil.getGridQuadrant(3,3, 1, 1));
        assertNull(GridUtil.getGridQuadrant(3,3, 1, 2));
        assertEquals(GridQuadrant.BOTTOM_LEFT, GridUtil.getGridQuadrant(3,3, 2, 0));
        assertNull(GridUtil.getGridQuadrant(3,3, 2, 1));
        assertEquals(GridQuadrant.BOTTOM_RIGHT, GridUtil.getGridQuadrant(3,3, 2, 2));
    }

    @Test
    public void test_getGridQuadrant_4x4()
    {
        //4x4
        // TL TL TR TR
        // TL TL TR TR
        // BL BL BR BR
        // BL BL BR BR

        assertEquals(GridQuadrant.TOP_LEFT, GridUtil.getGridQuadrant(4,4, 0, 0));
        assertEquals(GridQuadrant.TOP_LEFT, GridUtil.getGridQuadrant(4,4, 0, 1));
        assertEquals(GridQuadrant.TOP_LEFT, GridUtil.getGridQuadrant(4,4, 1, 0));
        assertEquals(GridQuadrant.TOP_LEFT, GridUtil.getGridQuadrant(4,4, 1, 1));

        assertEquals(GridQuadrant.TOP_RIGHT, GridUtil.getGridQuadrant(4,4, 0, 2));
        assertEquals(GridQuadrant.TOP_RIGHT, GridUtil.getGridQuadrant(4,4, 0, 3));
        assertEquals(GridQuadrant.TOP_RIGHT, GridUtil.getGridQuadrant(4,4, 1, 2));
        assertEquals(GridQuadrant.TOP_RIGHT, GridUtil.getGridQuadrant(4,4, 1, 3));

        assertEquals(GridQuadrant.BOTTOM_LEFT, GridUtil.getGridQuadrant(4,4, 2, 0));
        assertEquals(GridQuadrant.BOTTOM_LEFT, GridUtil.getGridQuadrant(4,4, 2, 1));
        assertEquals(GridQuadrant.BOTTOM_LEFT, GridUtil.getGridQuadrant(4,4, 3, 0));
        assertEquals(GridQuadrant.BOTTOM_LEFT, GridUtil.getGridQuadrant(4,4, 3, 1));

        assertEquals(GridQuadrant.BOTTOM_RIGHT, GridUtil.getGridQuadrant(4,4, 2, 2));
        assertEquals(GridQuadrant.BOTTOM_RIGHT, GridUtil.getGridQuadrant(4,4, 2, 3));
        assertEquals(GridQuadrant.BOTTOM_RIGHT, GridUtil.getGridQuadrant(4,4, 3, 2));
        assertEquals(GridQuadrant.BOTTOM_RIGHT, GridUtil.getGridQuadrant(4,4, 3, 3));
    }

    @Test
    public void test_getGridQuadrant_invalidInputs()
    {
        assertThrows(IllegalArgumentException.class, () -> GridUtil.getGridQuadrant(0,1,0,0));
        assertThrows(IllegalArgumentException.class, () -> GridUtil.getGridQuadrant(-1,1,0,0));
        assertThrows(IllegalArgumentException.class, () -> GridUtil.getGridQuadrant(1,0,0,0));
        assertThrows(IllegalArgumentException.class, () -> GridUtil.getGridQuadrant(1,-1,0,0));
        assertThrows(IllegalArgumentException.class, () -> GridUtil.getGridQuadrant(1,1,1,0));
        assertThrows(IllegalArgumentException.class, () -> GridUtil.getGridQuadrant(1,1,0,1));
        assertThrows(IllegalArgumentException.class, () -> GridUtil.getGridQuadrant(1,1,-1,0));
        assertThrows(IllegalArgumentException.class, () -> GridUtil.getGridQuadrant(1,1,0,-1));
    }
}
