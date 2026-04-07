package AllMaps;

import java.util.Random;

public class MapTestApplication {
    private static final int DATA_SIZE = 50000;
    private static final double[] LOAD_FACTORS = {0.30, 0.50, 0.70, 0.90};

    public static void main(String[] args) {
        exercise1Tests();
        exercise2Tests();
    }

    private static void exercise1Tests() {

        System.out.println("EXERCISE 1: HASH MAP LOAD FACTOR EXPERIMENT");


        Integer[] keys = generateRandomKeys(DATA_SIZE, 12345);

        System.out.printf("%-15s %-10s %-15s %-15s %-15s%n",
                "Map Type", "Load", "Insert (ms)", "Search (ms)", "Remove (ms)");

        for (double loadFactor : LOAD_FACTORS) {
            testChainHashMap(keys, loadFactor);
            testProbeHashMap(keys, loadFactor);
        }

    }

    private static void testChainHashMap(Integer[] keys, double loadFactor) {
        ChainHashMap<Integer, Integer> map = new ChainHashMap<>(17, 109345121, loadFactor);

        long insertStart = System.nanoTime();
        for (Integer key : keys) {
            map.put(key, key);
        }
        long insertEnd = System.nanoTime();

        long searchStart = System.nanoTime();
        for (Integer key : keys) {
            map.get(key);
        }
        long searchEnd = System.nanoTime();

        long removeStart = System.nanoTime();
        for (int i = 0; i < keys.length / 2; i++) {
            map.remove(keys[i]);
        }
        long removeEnd = System.nanoTime();

        printResults("ChainHashMap", loadFactor, insertStart, insertEnd, searchStart, searchEnd, removeStart, removeEnd);
    }

    private static void testProbeHashMap(Integer[] keys, double loadFactor) {
        ProbeHashMap<Integer, Integer> map = new ProbeHashMap<>(17, 109345121, loadFactor);

        long insertStart = System.nanoTime();
        for (Integer key : keys) {
            map.put(key, key);
        }
        long insertEnd = System.nanoTime();

        long searchStart = System.nanoTime();
        for (Integer key : keys) {
            map.get(key);
        }
        long searchEnd = System.nanoTime();

        long removeStart = System.nanoTime();
        for (int i = 0; i < keys.length / 2; i++) {
            map.remove(keys[i]);
        }
        long removeEnd = System.nanoTime();

        printResults("ProbeHashMap", loadFactor, insertStart, insertEnd, searchStart, searchEnd, removeStart, removeEnd);
    }

    private static void printResults(String mapName,
                                     double loadFactor,
                                     long insertStart, long insertEnd,
                                     long searchStart, long searchEnd,
                                     long removeStart, long removeEnd) {
        double insertMs = (insertEnd - insertStart) / 1_000_000.0;
        double searchMs = (searchEnd - searchStart) / 1_000_000.0;
        double removeMs = (removeEnd - removeStart) / 1_000_000.0;

        System.out.printf("%-15s %-10.2f %-15.3f %-15.3f %-15.3f%n",
                mapName, loadFactor, insertMs, searchMs, removeMs);
    }

    private static Integer[] generateRandomKeys(int size, long seed) {
        Integer[] keys = new Integer[size];
        Random random = new Random(seed);

        for (int i = 0; i < size; i++) {
            keys[i] = random.nextInt(Integer.MAX_VALUE);
        }

        return keys;
    }

    private static void exercise2Tests() {

        System.out.println("EXERCISE 2: SORTED TABLE MAP containsKey(k) TEST");


        SortedTableMap<Integer, String> map = new SortedTableMap<>();

        map.put(10, "Ten");
        map.put(20, null);
        map.put(30, "Thirty");

        System.out.println("Map contents: " + map.mapToString());
        System.out.println();

        System.out.println("Testing key 20:");
        System.out.println("get(20): " + map.get(20));
        System.out.println("containsKey(20): " + map.containsKey(20));
        System.out.println();

        System.out.println("Testing key 99:");
        System.out.println("get(99): " + map.get(99));
        System.out.println("containsKey(99): " + map.containsKey(99));
        System.out.println();

    }
}