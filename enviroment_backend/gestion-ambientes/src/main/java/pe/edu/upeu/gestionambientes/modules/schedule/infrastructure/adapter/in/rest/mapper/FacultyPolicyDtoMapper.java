package pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.mapper;

import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.schedule.domain.model.FacultyPolicy;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.FacultyPolicyRequest;
import pe.edu.upeu.gestionambientes.modules.schedule.infrastructure.adapter.in.rest.dto.FacultyPolicyResponse;

@Component
public class FacultyPolicyDtoMapper {
    
    public FacultyPolicy toDomain(FacultyPolicyRequest request) {
        return FacultyPolicy.builder()
                .idProfessionalSchool(request.getIdProfessionalSchool())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .travelMarginMinutes(request.getTravelMarginMinutes())
                .maxHoursPerDay(request.getMaxHoursPerDay())
                .maxConsecutiveHours(request.getMaxConsecutiveHours())
                .allowSplit(request.getAllowSplit())
                .minHoursAvailableMargin(request.getMinHoursAvailableMargin())
                .isActive(request.getIsActive())
                .build();
    }
    
    public FacultyPolicyResponse toResponse(FacultyPolicy domain) {
        return FacultyPolicyResponse.builder()
                .idFacultyPolicy(domain.getIdFacultyPolicy())
                .idProfessionalSchool(domain.getIdProfessionalSchool())
                .startTime(domain.getStartTime())
                .endTime(domain.getEndTime())
                .travelMarginMinutes(domain.getTravelMarginMinutes())
                .maxHoursPerDay(domain.getMaxHoursPerDay())
                .maxConsecutiveHours(domain.getMaxConsecutiveHours())
                .allowSplit(domain.getAllowSplit())
                .minHoursAvailableMargin(domain.getMinHoursAvailableMargin())
                .isActive(domain.getIsActive())
                .build();
    }
}