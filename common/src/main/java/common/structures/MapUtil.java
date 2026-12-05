package common.structures;

import com.google.common.base.Preconditions;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapUtil
{
    public static Map<Character,Integer> count(char[] keys)
    {
        Preconditions.checkArgument(keys != null);

        Map<Character,Integer> occurrences = new TreeMap<>();
        for(Character c : keys)
        {
            occurrences.compute(c, (_, v)->v==null?1:v+1);
        }
        return occurrences;
    }

    public static <K> Map<K,Integer> count(K[] keys)
    {
        Preconditions.checkArgument(keys != null);

        Map<K,Integer> occurrences = new HashMap<>();
        for(K k : keys)
        {
            occurrences.compute(k, (_, v)->v==null?1:v+1);
        }
        return occurrences;
    }

    public static <K> Map<K,Integer> count(Collection<K> keys)
    {
        Preconditions.checkArgument(keys != null);

        Map<K,Integer> occurrences = new HashMap<>();
        for(K k : keys)
        {
            occurrences.compute(k, (_, v)->v==null?1:v+1);
        }
        return occurrences;
    }

    public static <K,V extends Comparable<V>> V maxValue(Map<K,V> map)
    {
        Preconditions.checkArgument(map != null);
        Preconditions.checkArgument(!map.isEmpty());
        return map.values().stream().max(V::compareTo).orElseThrow();
    }

    public static <K,V extends Comparable<V>> V minValue(Map<K,V> map)
    {
        Preconditions.checkArgument(map != null);
        Preconditions.checkArgument(!map.isEmpty());
        return map.values().stream().min(V::compareTo).orElseThrow();
    }

    public static <K extends Comparable<K>,V> K minKey(Map<K,V> map)
    {
        Preconditions.checkArgument(map != null);
        Preconditions.checkArgument(!map.isEmpty());
        return map.keySet().stream().min(K::compareTo).orElseThrow();
    }

    public static <K extends Comparable<K>,V> K maxKey(Map<K,V> map)
    {
        Preconditions.checkArgument(map != null);
        Preconditions.checkArgument(!map.isEmpty());
        return map.keySet().stream().max(K::compareTo).orElseThrow();
    }

    public static <K> Map.Entry<K, Integer> mostFrequentEntry(Map<K,Integer> frequencesMap)
    {
        Preconditions.checkArgument(frequencesMap != null);
        Preconditions.checkArgument(!frequencesMap.isEmpty());
        return frequencesMap.entrySet().stream().max(Map.Entry.comparingByValue()).orElseThrow();
    }

    public static <K> K mostFrequentKey(Map<K,Integer> frequencesMap)
    {
        Preconditions.checkArgument(frequencesMap != null);
        Preconditions.checkArgument(!frequencesMap.isEmpty());
        return frequencesMap.entrySet().stream().max(Map.Entry.comparingByValue()).orElseThrow().getKey();
    }

    public static <K> K removeMostFrequent(Map<K,Integer> frequencesMap)
    {
        Preconditions.checkArgument(frequencesMap != null);
        Preconditions.checkArgument(!frequencesMap.isEmpty());
        K mostFrequentKey =  mostFrequentKey(frequencesMap);
        frequencesMap.remove(mostFrequentKey);
        return mostFrequentKey;
    }

    public static <K> Map.Entry<K, Integer> leastFrequentEntry(Map<K,Integer> frequencesMap)
    {
        Preconditions.checkArgument(frequencesMap != null);
        Preconditions.checkArgument(!frequencesMap.isEmpty());
        return frequencesMap.entrySet().stream().min(Map.Entry.comparingByValue()).orElseThrow();
    }

    public static <K> K leastFrequentKey(Map<K,Integer> frequencesMap)
    {
        Preconditions.checkArgument(frequencesMap != null);
        Preconditions.checkArgument(!frequencesMap.isEmpty());
        return frequencesMap.entrySet().stream().min(Map.Entry.comparingByValue()).orElseThrow().getKey();
    }

    public static <K> K removeLeastFrequent(Map<K,Integer> frequencesMap)
    {
        Preconditions.checkArgument(frequencesMap != null);
        Preconditions.checkArgument(!frequencesMap.isEmpty());
        K leastFrequentKey =  leastFrequentKey(frequencesMap);
        frequencesMap.remove(leastFrequentKey);
        return leastFrequentKey;
    }
}
