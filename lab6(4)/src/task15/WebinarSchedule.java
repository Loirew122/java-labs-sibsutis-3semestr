package task15;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

final class WebinarSchedule {
    private WebinarSchedule() {
    }

    static List<Session> plan(LocalDate firstDate, LocalTime localTime, ZoneId organizerZone,
            int sessionCount, Period interval, Duration sessionDuration) {
        if (sessionCount <= 0 || interval.isZero() || interval.isNegative()
                || sessionDuration.isZero() || sessionDuration.isNegative()) {
            throw new IllegalArgumentException("Количество занятий, интервал и длительность должны быть положительными");
        }

        List<Session> sessions = new ArrayList<>();
        LocalDate date = firstDate;
        for (int i = 0; i < sessionCount; i++) {
            ZonedDateTime start = resolveStart(date.atTime(localTime), organizerZone);
            sessions.add(new Session(start, start.plus(sessionDuration)));
            date = date.plus(interval);
        }
        return List.copyOf(sessions);
    }

    static ZonedDateTime resolveStart(LocalDateTime requestedTime, ZoneId zone) {
        List<ZoneOffset> offsets = zone.getRules().getValidOffsets(requestedTime);
        if (offsets.isEmpty()) {
            throw new IllegalArgumentException("Время не существует в зоне " + zone + ": " + requestedTime);
        }
        if (offsets.size() > 1) {
            throw new IllegalArgumentException("Время повторяется в зоне " + zone + ": " + requestedTime);
        }
        return ZonedDateTime.ofStrict(requestedTime, offsets.get(0), zone);
    }

    record Session(ZonedDateTime start, ZonedDateTime end) {
    }
}
