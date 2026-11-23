package task14;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

final class LruCache<K, V>{
    private final int capacity;
    private Map<K, V> map; 

    LruCache(int capacity) {
        if(capacity<=0) throw new IllegalArgumentException("error");
        this.capacity = capacity;
        map = new LinkedHashMap<>(capacity, 0.75f, true);
    }
    public V get(K key){
        
        return map.get(key);

    }
    public void put(K key, V value){
        Objects.requireNonNull(key);
        Objects.requireNonNull(value);
        map.put(key, value);
        if (map.size() > capacity){
            Iterator<Map.Entry<K, V>> iterator = map.entrySet().iterator();
            iterator.next();
            iterator.remove();
        }
    }    
    @Override
    public String toString(){
        return map.toString();
    }

}
