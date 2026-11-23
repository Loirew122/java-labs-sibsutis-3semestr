package task12;

import java.util.List;
import java.util.Optional;
interface Repository<ID, T>{
    public void save(T item);
    public Optional<T> findById(ID key);
    public List<T> findAll();
    public boolean deleteById(ID key);
}