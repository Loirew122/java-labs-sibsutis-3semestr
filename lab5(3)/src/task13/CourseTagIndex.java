package task13;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import  task13.Task13Main.CourseId;
import  task13.Task13Main.Tag;

final class CourseTagIndex{
    private Map<Tag, Set<CourseId>> map = new HashMap<>();
    public void add(Tag tag, CourseId id){
        Set<CourseId> ids = map.computeIfAbsent(tag, key->new HashSet<>()); // Лямбда: принимает ключ k (игнорирует его) и возвращает пустой Set как новое значение для map.
        ids.add(id);
        
    }
    public void remove(CourseId id){
        Iterator<Map.Entry<Tag, Set<CourseId>>> iterator = map.entrySet().iterator();
        while(iterator.hasNext()){
            Map.Entry<Tag, Set<CourseId>> entry = iterator.next();
            Set<CourseId> ids = entry.getValue();
            ids.remove(id);
            if (ids.isEmpty()) iterator.remove();
        }
    }
    public Set<CourseId> found(List<Tag> tags){
        if(tags.isEmpty()) return Set.of();
        Tag tag = tags.get(0);
        Set<CourseId> idsForTag = map.get(tag);
        if (idsForTag == null) return Set.of();
        Set<CourseId> result = new HashSet<>(idsForTag);
        for (int i = 1; i<tags.size(); i++){
            tag = tags.get(i);
            idsForTag = map.get(tag);
            if (idsForTag == null) return Set.of();
            result.retainAll(idsForTag);
        }
        return result;

    }
}