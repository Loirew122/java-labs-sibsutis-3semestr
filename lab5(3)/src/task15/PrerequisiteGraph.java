package task15;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.StringJoiner;

final class PrerequisiteGraph<T> {
    private enum State {
        VISITING, DONE
    }

    private final Map<T, Set<T>> prerequisites = new LinkedHashMap<>();

    public void addCourse(T course) {
        Objects.requireNonNull(course, "Курс не может быть null");
        prerequisites.computeIfAbsent(course, key -> new LinkedHashSet<>());
    }

    public void addPrerequisite(T course, T prerequisite) {
        Set<T> required = prerequisites.get(course);
        if (required == null) {
            throw new IllegalArgumentException("Неизвестный курс: " + course);
        }
        if (!prerequisites.containsKey(prerequisite)) {
            throw new IllegalArgumentException("Неизвестный курс: " + prerequisite);
        }
        required.add(prerequisite);
    }

    public List<T> studyOrder() {
        Map<T, State> states = new HashMap<>();
        List<T> path = new ArrayList<>();
        List<T> order = new ArrayList<>();

        for (T course : prerequisites.keySet()) {
            visit(course, states, path, order);
        }
        return order;
    }

    private void visit(T course, Map<T, State> states, List<T> path, List<T> order) {
        State state = states.get(course);
        if (state == State.DONE) {
            return;
        }
        if (state == State.VISITING) {
            throw new IllegalStateException("Цикл зависимостей: " + cyclePath(course, path));
        }

        // Путь хранит только курсы, обход которых ещё не завершён.
        states.put(course, State.VISITING);
        path.add(course);
        for (T prerequisite : prerequisites.get(course)) {
            visit(prerequisite, states, path, order);
        }

        path.remove(path.size() - 1);
        states.put(course, State.DONE);
        order.add(course);
    }

    private String cyclePath(T course, List<T> path) {
        StringJoiner cycle = new StringJoiner(" → ");
        for (int i = path.indexOf(course); i < path.size(); i++) {
            cycle.add(String.valueOf(path.get(i)));
        }
        cycle.add(String.valueOf(course));
        return cycle.toString();
    }
}
