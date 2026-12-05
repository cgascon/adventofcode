package common.structures;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class PairTest
{
    @Test
    public void test_constructor()
    {
        Pair<String, String> pair = new Pair<>("a", "b");
        assertEquals("a", pair.getLeft());
        assertEquals("b", pair.getRight());
    }

    @Test
    public void test_setters()
    {
        Pair<String, String> pair = new Pair<>("a", "b");
        pair.setLeft("c");
        pair.setRight("d");
        assertEquals("c", pair.getLeft());
        assertEquals("d", pair.getRight());
    }

    @Test
    public void test_equals()
    {
        Pair<String, String> pair = new Pair<>("a", "b");
        Pair<String, String> samePair = new Pair<>("a", "b");
        Pair<String, String> differentLeft = new Pair<>("c", "b");
        Pair<String, String> differentRight = new Pair<>("a", "c");
        Pair<String, String> totallyDifferent = new Pair<>("c", "d");

        assertEquals(pair, pair);
        assertEquals(pair, samePair);
        //noinspection ConstantValue,SimplifiableAssertion
        assertFalse(pair.equals(null));
        //noinspection SimplifiableAssertion,EqualsBetweenInconvertibleTypes
        assertFalse(pair.equals(10L));
        assertNotEquals(pair, differentLeft);
        assertNotEquals(pair, differentRight);
        assertNotEquals(pair, totallyDifferent);
    }

    @Test
    public void test_hashCode()
    {
        Pair<String, String> pair = new Pair<>("a", "b");
        Pair<String, String> samePair = new Pair<>("a", "b");
        Pair<String, String> differentLeft = new Pair<>("c", "b");
        Pair<String, String> differentRight = new Pair<>("a", "c");
        Pair<String, String> totallyDifferent = new Pair<>("c", "d");

        Map<Pair<String, String>, Integer> map = new HashMap<>();
        map.put(pair, 1);
        map.put(samePair, 2);
        map.put(differentLeft, 3);
        map.put(differentRight, 4);
        map.put(totallyDifferent, 5);

        assertEquals(4, map.size());
        assertTrue(map.containsKey(pair));
        assertEquals(2, map.get(pair));
        assertTrue(map.containsKey(differentLeft));
        assertTrue(map.containsKey(differentRight));
        assertTrue(map.containsKey(totallyDifferent));
    }
}