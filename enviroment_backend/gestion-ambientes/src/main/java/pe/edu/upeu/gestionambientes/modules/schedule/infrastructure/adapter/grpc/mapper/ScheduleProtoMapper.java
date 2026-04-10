package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.grpc.mapper;

import schedule.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import pe.edu.upeu.gestionambientes.modules.course.domain.model.Teacher;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Maps Java domain entities to Protobuf payloads for the Rust ScheduleOptimizer.
 *
 * Responsibilities:
 * - Convert CourseAssignment → CourseAssignmentPayload
 * - Convert TeacherAvailability → TeacherAvailabilityPayload
 * - Convert AcademicSpace → AcademicSpacePayload
 * - Convert FacultyPolicy → FacultyPolicyPayload
 * - Build FacultyBatchRequest from all the above
 */
@Component
@RequiredArgsConstructor
public class ScheduleProtoMapper {

    /**
     * Builds a FacultyBatchRequest from Java domain entities.
     *
     * @param idFaculty Faculty ID (maps to id_professional_school in DB)
     * @param facultyName Human-readable faculty name
     * @param assignments Course assignments for this faculty (must have isAssigned=false)
     * @param teachers All teachers (local + general; separated by checking availability)
     * @param teacherAvailabilities All teacher availability records
     * @param spaces All academic spaces (shared across faculties)
     * @param policy Scheduling policy for this faculty
     * @param generalTeacherIds IDs of teachers that teach in multiple faculties
     * @param groupCapacities Map of idGroup → capacity (must be provided by caller)
     * @return FacultyBatchRequest ready to send to Rust
     */
    public FacultyBatchRequest toFacultyBatchRequest(
            Long idFaculty,
            String facultyName,
            List<CourseAssignment> assignments,
            List<Teacher> teachers,
            List<TeacherAvailability> teacherAvailabilities,
            List<AcademicSpace> spaces,
            FacultyPolicy policy,
            Set<Long> generalTeacherIds,
            Map<Long, Integer> groupCapacities) {

        FacultyBatchRequest.Builder builder = FacultyBatchRequest.newBuilder()
                .setIdFaculty(idFaculty)
                .setFacultyName(facultyName != null ? facultyName : "Facultad " + idFaculty);

        // Convert assignments
        for (CourseAssignment ca : assignments) {
            builder.addAssignments(toCourseAssignmentPayload(ca, groupCapacities));
        }

        // Convert spaces
        for (AcademicSpace space : spaces) {
            builder.addSpaces(toAcademicSpacePayload(space));
        }

        // Convert teacher availabilities
        for (TeacherAvailability ta : teacherAvailabilities) {
            builder.addAvailabilities(toTeacherAvailabilityPayload(ta));
        }

        // Set policy
        builder.setPolicy(toFacultyPolicyPayload(policy));

        // Mark general teachers
        for (Long id : generalTeacherIds) {
            builder.addGeneralTeacherIds(id);
        }

        return builder.build();
    }

    /**
     * Convert a CourseAssignment to a CourseAssignmentPayload.
     * Respects the is_locked flag for re-planning scenarios.
     *
     * @param ca Course assignment to convert
     * @param groupCapacities Map of idGroup → capacity (for best-fit room packing)
     */
    public CourseAssignmentPayload toCourseAssignmentPayload(CourseAssignment ca, Map<Long, Integer> groupCapacities) {
        Long idGroup = ca.getIdGroup() != null ? ca.getIdGroup() : 0L;
        Integer capacity = groupCapacities != null ? groupCapacities.getOrDefault(idGroup, 0) : 0;

        CourseAssignmentPayload.Builder builder = CourseAssignmentPayload.newBuilder()
                .setIdCourseAssignment(ca.getIdCourseAssignment() != null ? ca.getIdCourseAssignment() : 0)
                .setIdTeacher(ca.getIdTeacher() != null ? ca.getIdTeacher() : 0)
                .setIdGroup(idGroup)
                .setGroupCapacity(capacity)
                .setTotalHours(ca.getTotalHours() != null ? ca.getTotalHours() : 0)
                .setAssignedHours(ca.getAssignedHours() != null ? ca.getAssignedHours() : 0)
                .setIsSplittable(ca.getIsSplittable() != null && ca.getIsSplittable())
                .setSplitHours(ca.getSplitHours() != null ? ca.getSplitHours() : 0)
                .setPriority(ca.getPriority() != null ? ca.getPriority() : 1)
                .setIsLocked(false); // Not using locked placements in Sprint 1

        return builder.build();
    }

    /**
     * Convert an AcademicSpace to an AcademicSpacePayload.
     */
    public AcademicSpacePayload toAcademicSpacePayload(AcademicSpace space) {
        return AcademicSpacePayload.newBuilder()
                .setIdAcademicSpace(space.getIdAcademicSpace() != null ? space.getIdAcademicSpace() : 0)
                .setCapacity(space.getCapacity() != null ? space.getCapacity() : 0)
                .setIdBuilding(space.getIdBuilding() != null ? space.getIdBuilding() : 0)
                .setIdFloor(space.getIdFloor() != null ? space.getIdFloor() : 0)
                .build();
    }

    /**
     * Convert a TeacherAvailability to a TeacherAvailabilityPayload.
     */
    public TeacherAvailabilityPayload toTeacherAvailabilityPayload(TeacherAvailability ta) {
        return TeacherAvailabilityPayload.newBuilder()
                .setIdTeacher(ta.getIdTeacher() != null ? ta.getIdTeacher() : 0)
                .setIdWeekDay(ta.getIdWeekDay() != null ? ta.getIdWeekDay().intValue() : 1)
                .setStartTime(ProtoTimeMapper.localTimeToMinutes(ta.getStartTime()))
                .setEndTime(ProtoTimeMapper.localTimeToMinutes(ta.getEndTime()))
                .build();
    }

    /**
     * Convert a FacultyPolicy to a FacultyPolicyPayload.
     * Maps minHoursAvailableMargin (hours) to maxStudentGapMinutes (minutes) for anti-gap policy.
     */
    public FacultyPolicyPayload toFacultyPolicyPayload(FacultyPolicy policy) {
        // Convert minimum available margin (hours) to maximum gap (minutes)
        // e.g., minHoursAvailableMargin = 1 hour → maxStudentGapMinutes = 60 minutes
        int maxGapMinutes = 0;
        if (policy.getMinHoursAvailableMargin() != null && policy.getMinHoursAvailableMargin() > 0) {
            maxGapMinutes = policy.getMinHoursAvailableMargin() * 60;
        }

        return FacultyPolicyPayload.newBuilder()
                .setIdFaculty(policy.getIdFacultyPolicy() != null ? policy.getIdFacultyPolicy() : 0)
                .setMaxConsecutiveHours(policy.getMaxConsecutiveHours() != null ? policy.getMaxConsecutiveHours() : 4)
                .setTravelMarginMinutes(policy.getTravelMarginMinutes() != null ? policy.getTravelMarginMinutes() : 5)
                .setDayStartTime(ProtoTimeMapper.localTimeToMinutes(policy.getStartTime()))
                .setDayEndTime(ProtoTimeMapper.localTimeToMinutes(policy.getEndTime()))
                .setMaxStudentGapMinutes(maxGapMinutes)
                .build();
    }

    /**
     * Convert a ScheduledBlock proto to a Schedule domain entity.
     */
    public Schedule toScheduleEntity(ScheduledBlock block, Long idTypeHour) {
        Schedule schedule = new Schedule();
        schedule.setIdCourseAssignment(block.getIdCourseAssignment());
        schedule.setIdAcademicSpace(block.getIdAcademicSpace());
        schedule.setIdWeekDay(block.getWeekDay());
        schedule.setStartTime(ProtoTimeMapper.minutesToLocalTime((int) block.getStartTime()));
        schedule.setEndTime(ProtoTimeMapper.minutesToLocalTime((int) block.getEndTime()));
        schedule.setIdTypeHour(idTypeHour);
        schedule.setIsActive(true);
        schedule.setIsLocked(false);
        schedule.setStatus("ASIGNADO");
        return schedule;
    }

    /**
     * Convert a ScheduleConflict proto to a domain record (simple DTO).
     */
    public ScheduleConflictRecord toScheduleConflictRecord(UnresolvedConflict conflict, Long idFaculty) {
        return ScheduleConflictRecord.builder()
                .idCourseAssignment(conflict.getIdCourseAssignment())
                .idFaculty(idFaculty)
                .reason(conflict.getReason())
                .reasonCode(conflict.getReasonCode())
                .retryCount((long) conflict.getRetryCount())
                .build();
    }

    /**
     * Simple DTO to hold schedule conflict info before persistence.
     */
    public static class ScheduleConflictRecord {
        public final Long idCourseAssignment;
        public final Long idFaculty;
        public final String reason;
        public final String reasonCode;
        public final Long retryCount;

        public ScheduleConflictRecord(Long idCourseAssignment, Long idFaculty, String reason, String reasonCode, Long retryCount) {
            this.idCourseAssignment = idCourseAssignment;
            this.idFaculty = idFaculty;
            this.reason = reason;
            this.reasonCode = reasonCode;
            this.retryCount = retryCount;
        }

        public static ScheduleConflictRecordBuilder builder() {
            return new ScheduleConflictRecordBuilder();
        }

        public static class ScheduleConflictRecordBuilder {
            private Long idCourseAssignment;
            private Long idFaculty;
            private String reason;
            private String reasonCode;
            private Long retryCount;

            public ScheduleConflictRecordBuilder idCourseAssignment(Long id) {
                this.idCourseAssignment = id;
                return this;
            }

            public ScheduleConflictRecordBuilder idFaculty(Long id) {
                this.idFaculty = id;
                return this;
            }

            public ScheduleConflictRecordBuilder reason(String r) {
                this.reason = r;
                return this;
            }

            public ScheduleConflictRecordBuilder reasonCode(String code) {
                this.reasonCode = code;
                return this;
            }

            public ScheduleConflictRecordBuilder retryCount(Long count) {
                this.retryCount = count;
                return this;
            }

            public ScheduleConflictRecord build() {
                return new ScheduleConflictRecord(idCourseAssignment, idFaculty, reason, reasonCode, retryCount);
            }
        }
    }
}
