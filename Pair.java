import java.util.Objects;
public class Pair <K,V> {
    private final K key;
    private final V value;

    public Pair(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Key can not be null");
        }
        this.key = key;
        this.value = value;
    }

    public static <K, V> Pair<K, V> create(K key, V value) {
        return new Pair<>(key, value);
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "(Key: " + key + ", Value: " + value + ")";
    }

    @Override
    public boolean equals(Object O) {
        if (this == O)
            return true;
        if (!(O instanceof Pair<?, ?>))
            return false;
        Pair<?, ?> other = (Pair<?, ?>) O;
        return Objects.equals(key, other.key) &&
                Objects.equals(value, other.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }

}