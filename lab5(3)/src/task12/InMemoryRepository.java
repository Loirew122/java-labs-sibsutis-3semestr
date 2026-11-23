package task12;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

final class  InMemoryRepository<ID, T> implements Repository<ID, T>{
    private Map<ID, T> map = new HashMap<>();
    // универсальная инструкция по извлечению ключа
    private Function<T, ID> idExtractor;
    
    InMemoryRepository(Function<T, ID> extractor){
        this.idExtractor = Objects.requireNonNull(extractor);
    }
    public void save(T item){
        Objects.requireNonNull(item);
        // apply единственный метод который реализует интерфейс и он запускает переданную нами функцию и возвращает ее результат
        ID id = idExtractor.apply(item);
        Objects.requireNonNull(id);
        map.put(id, item);
    }
    public Optional<T> findById(ID key){
        Objects.requireNonNull(key);
        return Optional.ofNullable(map.get(key));
    }
    public List<T> findAll(){
        return List.copyOf(map.values());
    }
    public boolean deleteById(ID key){
        Objects.requireNonNull(key);
        if (map.remove(key) == null) return false;
        return true;
    }
}

