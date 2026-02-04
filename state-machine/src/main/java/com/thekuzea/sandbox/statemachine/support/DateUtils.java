package com.thekuzea.sandbox.statemachine.support;

import java.sql.Timestamp;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class DateUtils {

    public static LocalDateTime toUtcLocalDateTime(final Timestamp timestamp) {
        if (timestamp == null) {
            return null;
        }
        return LocalDateTime.ofInstant(timestamp.toInstant(), ZoneOffset.UTC);
    }

    public static LocalDateTime toLocalDateTime(final Timestamp timestamp, final String timezone) {
        if (timestamp == null || timezone == null) {
            return null;
        }
        return LocalDateTime.ofInstant(timestamp.toInstant(), ZoneId.of(timezone));
    }

    public static Timestamp toTimestampAtZone(final LocalDateTime localDateTime, final ZoneOffset timezone) {
        if (localDateTime == null || timezone == null) {
            return null;
        }
        return Timestamp.from(localDateTime.atZone(timezone).toInstant());
    }

    public static ZoneOffset toZoneOffset(final LocalDateTime localDateTime, final String timezone) {
        return ZoneId.of(timezone)
                .getRules()
                .getOffset(localDateTime);
    }

    public static Timestamp getTimestampWithClock(final Clock clock) {
        final OffsetDateTime now = OffsetDateTime.now(clock);
        return Timestamp.from(now.toInstant());
    }
}
