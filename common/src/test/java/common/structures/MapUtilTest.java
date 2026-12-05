package common.structures;

import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class MapUtilTest
{
    @Test
    public void test_countCharsArray_nullInput()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.count((char[]) null));
    }

    @Test
    public void test_countCharsArray_emptyInput()
    {
        Map<Character,Integer> counts = MapUtil.count(new char[]{});
        assertNotNull(counts);
        assertEquals(0, counts.size());
    }

    @Test
    public void test_countCharsArray()
    {
        Map<Character,Integer> counts = MapUtil.count(new char[]{'A','B','A','B','A','C'});
        assertNotNull(counts);
        assertEquals(3, counts.size());
        assertEquals(3, counts.get('A').intValue());
        assertEquals(2, counts.get('B').intValue());
        assertEquals(1, counts.get('C').intValue());
    }

    @Test
    public void test_countObjectArray_nullInput()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.count((Character[]) null));
    }

    @Test
    public void test_countObjectArray_emptyInput()
    {
        Map<Character,Integer> counts = MapUtil.count(new Character[]{});
        assertNotNull(counts);
        assertEquals(0, counts.size());
    }

    @Test
    public void test_countObjectArray()
    {
        Map<Character,Integer> counts = MapUtil.count(new Character[]{'A','B','A','B','A','C'});
        assertNotNull(counts);
        assertEquals(3, counts.size());
        assertEquals(3, counts.get('A').intValue());
        assertEquals(2, counts.get('B').intValue());
        assertEquals(1, counts.get('C').intValue());
    }

    @Test
    public void test_countCollection_nullInput()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.count((List<Character>) null));
    }

    @Test
    public void test_countCollection_emptyInput()
    {
        Map<Character,Integer> counts = MapUtil.count(new ArrayList<>());
        assertNotNull(counts);
        assertEquals(0, counts.size());
    }

    @Test
    public void test_countCollection()
    {
        Map<Character,Integer> counts = MapUtil.count(Arrays.asList('A','B','A','B','A','C'));
        assertNotNull(counts);
        assertEquals(3, counts.size());
        assertEquals(3, counts.get('A').intValue());
        assertEquals(2, counts.get('B').intValue());
        assertEquals(1, counts.get('C').intValue());
    }

    @Test
    public void test_maxValue()
    {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",3);
        map.put("B",2);
        map.put("C",1);

        assertEquals(3, MapUtil.maxValue(map));
    }

    @Test
    public void test_maxValue_nullMap()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.maxValue(null));
    }

    @Test
    public void test_maxValue_emptyMap()
    {
        assertThrows(IllegalArgumentException.class, () -> MapUtil.maxValue(new HashMap<String,Integer>()));
    }

    @Test
    public void test_minValue()
    {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",3);
        map.put("B",2);
        map.put("C",1);

        assertEquals(1, MapUtil.minValue(map));
    }

    @Test
    public void test_minValue_nullMap()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.minValue(null));
    }

    @Test
    public void test_minValue_emptyMap()
    {
        assertThrows(IllegalArgumentException.class, () -> MapUtil.minValue(new HashMap<String,Integer>()));
    }

    @Test
    public void test_minKey()
    {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",3);
        map.put("B",2);
        map.put("C",1);

        assertEquals("A", MapUtil.minKey(map));
    }

    @Test
    public void test_minKey_nullMap()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.minKey(null));
    }

    @Test
    public void test_minKey_emptyMap()
    {
        assertThrows(IllegalArgumentException.class, () -> MapUtil.minKey(new HashMap<String,Integer>()));
    }

    @Test
    public void test_maxKey()
    {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",3);
        map.put("B",2);
        map.put("C",1);

        assertEquals("C", MapUtil.maxKey(map));
    }

    @Test
    public void test_maxKey_nullMap()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.maxKey(null));
    }

    @Test
    public void test_maxKey_emptyMap()
    {
        assertThrows(IllegalArgumentException.class, () -> MapUtil.maxKey(new HashMap<String,Integer>()));
    }

    @Test
    public void test_mostFrequentEntry()
    {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",3);
        map.put("B",2);
        map.put("C",1);

        var maxEntry = MapUtil.mostFrequentEntry(map);
        assertEquals("A", maxEntry.getKey());
        assertEquals(3, maxEntry.getValue());
    }

    @Test
    public void test_mostFrequentEntry_nullMap()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.mostFrequentEntry(null));
    }

    @Test
    public void test_mostFrequentEntry_emptyMap()
    {
        assertThrows(IllegalArgumentException.class, () -> MapUtil.mostFrequentEntry(new HashMap<String,Integer>()));
    }

    @Test
    public void test_mostFrequentKey()
    {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",3);
        map.put("B",2);
        map.put("C",1);

        assertEquals("A", MapUtil.mostFrequentKey(map));
    }

    @Test
    public void test_mostFrequentKey_nullMap()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.mostFrequentKey(null));
    }

    @Test
    public void test_mostFrequentKey_emptyMap()
    {
        assertThrows(IllegalArgumentException.class, () -> MapUtil.mostFrequentKey(new HashMap<String,Integer>()));
    }

    @Test
    public void test_removeMostFrequent()
    {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",3);
        map.put("B",2);
        map.put("C",1);

        assertEquals("A", MapUtil.removeMostFrequent(map));
        assertFalse(map.containsKey("A"));
        assertEquals(2, map.size());
        assertTrue(map.containsKey("B"));
        assertTrue(map.containsKey("C"));
    }

    @Test
    public void test_removeMostFrequent_nullMap()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.removeMostFrequent(null));
    }

    @Test
    public void test_removeMostFrequent_emptyMap()
    {
        assertThrows(IllegalArgumentException.class, () -> MapUtil.removeMostFrequent(new HashMap<String,Integer>()));
    }

    @Test
    public void test_leastFrequentEntry()
    {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",3);
        map.put("B",2);
        map.put("C",1);

        var maxEntry = MapUtil.leastFrequentEntry(map);
        assertEquals("C", maxEntry.getKey());
        assertEquals(1, maxEntry.getValue());
    }

    @Test
    public void test_leastFrequentEntry_nullMap()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.leastFrequentEntry(null));
    }

    @Test
    public void test_leastFrequentEntry_emptyMap()
    {
        assertThrows(IllegalArgumentException.class, () -> MapUtil.leastFrequentEntry(new HashMap<String,Integer>()));
    }

    @Test
    public void test_leastFrequentKey()
    {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",3);
        map.put("B",2);
        map.put("C",1);

        assertEquals("C", MapUtil.leastFrequentKey(map));
    }

    @Test
    public void test_leastFrequentKey_nullMap()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.leastFrequentKey(null));
    }

    @Test
    public void test_leastFrequentKey_emptyMap()
    {
        assertThrows(IllegalArgumentException.class, () -> MapUtil.leastFrequentKey(new HashMap<String,Integer>()));
    }

    @Test
    public void test_removeLeastFrequent()
    {
        Map<String, Integer> map = new HashMap<>();
        map.put("A",3);
        map.put("B",2);
        map.put("C",1);

        assertEquals("C", MapUtil.removeLeastFrequent(map));
        assertFalse(map.containsKey("C"));
        assertEquals(2, map.size());
        assertTrue(map.containsKey("A"));
        assertTrue(map.containsKey("B"));
    }

    @Test
    public void test_removeLeastFrequent_nullMap()
    {
        //noinspection DataFlowIssue
        assertThrows(IllegalArgumentException.class, () -> MapUtil.removeLeastFrequent(null));
    }

    @Test
    public void test_removeLeastFrequent_emptyMap()
    {
        assertThrows(IllegalArgumentException.class, () -> MapUtil.removeLeastFrequent(new HashMap<String,Integer>()));
    }
}
