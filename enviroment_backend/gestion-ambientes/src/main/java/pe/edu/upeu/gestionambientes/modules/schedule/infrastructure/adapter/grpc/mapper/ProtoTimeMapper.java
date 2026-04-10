package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.grpc.mapper;

import java.time.LocalTime;

/**
 * Converts between Java LocalTime and protobuf int32 minutes-since-midnight.
 *
 * Rust motor convention: times are encoded as int32 (0..1440), where:
 * - 0 = 00:00 (midnight)
 * - 420 = 07:00 (07:00 AM)
 * - 1320 = 22:00 (22:00 / 10 PM)
 * - 1440 = 24:00 (midnight again, end of day boundary)
 */
public class ProtoTimeMapper {

    /**
     * Converts a LocalTime to minutes since midnight.
     */
    public static int localTimeToMinutes(LocalTime time) {
        if (time == null) {
            return 0;
        }
        return time.getHour() * 60 + time.getMinute();
    }

    /**
     * Converts minutes since midnight to a LocalTime.
     */
    public static LocalTime minutesToLocalTime(int minutes) {
        minutes = Math.max(0, Math.min(1440, minutes)); // Clamp [0..1440]
        int hours = minutes / 60;
        int mins = minutes % 60;
        return LocalTime.of(hours, mins);
    }

    /**
     * Helper: round a LocalTime to the nearest 5-minute interval (for grid alignment).
     */
    public static LocalTime roundToNearestSlot(LocalTime time, int slotGranularityMinutes) {
        int totalMinutes = localTimeToMinutes(time);
        int rounded = (totalMinutes + slotGranularityMinutes / 2) / slotGranularityMinutes * slotGranularityMinutes;
        return minutesToLocalTime(rounded);
    }
}
