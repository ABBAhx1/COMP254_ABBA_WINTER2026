package AllMaps;

import java.util.ArrayList;
import java.util.Comparator;

public class SortedTableMap<K, V> extends AbstractMap<K, V> {
    private ArrayList<MapEntry<K, V>> table = new ArrayList<>();
    private Comparator<K> comp;

    public SortedTableMap() {
        this(new DefaultComparator<K>());
    }

    public SortedTableMap(Comparator<K> c) {
        comp = c;
    }

    private int compare(K a, K b) {
        return comp.compare(a, b);
    }

    private void checkKey(K key) throws IllegalArgumentException {
        try {
            comp.compare(key, key);
        } catch (ClassCastException e) {
            throw new IllegalArgumentException("Incompatible key");
        }
    }

    private int compare(K key, MapEntry<K, V> entry) {
        return comp.compare(key, entry.getKey());
    }


    private int findIndex(K key, int low, int high) {
        if (high < low) {
            return high + 1;
        }

        int mid = (low + high) / 2;
        int compResult = compare(key, table.get(mid));

        if (compResult == 0) {
            return mid;
        } else if (compResult < 0) {
            return findIndex(key, low, mid - 1);
        } else {
            return findIndex(key, mid + 1, high);
        }
    }

    private int findIndex(K key) {
        return findIndex(key, 0, table.size() - 1);
    }

    @Override
    public int size() {
        return table.size();
    }

    @Override
    public V get(K key) {
        checkKey(key);
        int j = findIndex(key);
        if (j == size() || compare(key, table.get(j)) != 0) {
            return null;
        }
        return table.get(j).getValue();
    }

    @Override
    public V put(K key, V value) {
        checkKey(key);
        int j = findIndex(key);
        if (j < size() && compare(key, table.get(j)) == 0) {
            return table.get(j).setValue(value);
        }
        table.add(j, new MapEntry<>(key, value));
        return null;
    }

    @Override
    public V remove(K key) {
        checkKey(key);
        int j = findIndex(key);
        if (j == size() || compare(key, table.get(j)) != 0) {
            return null;
        }
        return table.remove(j).getValue();
    }

    public boolean containsKey(K key) {
        checkKey(key);
        int j = findIndex(key);
        return j < size() && compare(key, table.get(j)) == 0;
    }

    @Override
    public Iterable<Entry<K, V>> entrySet() {
        ArrayList<Entry<K, V>> buffer = new ArrayList<>();
        buffer.addAll(table);
        return buffer;
    }

    public Entry<K, V> firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return table.get(0);
    }

    public Entry<K, V> lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return table.get(table.size() - 1);
    }
}