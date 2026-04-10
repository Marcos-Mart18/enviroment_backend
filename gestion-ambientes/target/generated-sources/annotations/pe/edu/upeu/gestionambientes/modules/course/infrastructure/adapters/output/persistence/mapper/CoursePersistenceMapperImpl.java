package pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Course;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.CourseType;
import pe.edu.upeu.gestionambientes.modules.course.domain.model.Plan;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.CourseEntity;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.CourseTypeEntity;
import pe.edu.upeu.gestionambientes.modules.course.infrastructure.adapters.output.persistence.entity.PlanEntity;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-10T09:20:45-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Arch Linux)"
)
@Component
public class CoursePersistenceMapperImpl implements CoursePersistenceMapper {

    @Override
    public CourseEntity toEntity(Course course) {
        if ( course == null ) {
            return null;
        }

        CourseEntity courseEntity = new CourseEntity();

        courseEntity.setIdCourse( course.getIdCourse() );
        courseEntity.setName( course.getName() );
        courseEntity.setCode( course.getCode() );
        courseEntity.setDescription( course.getDescription() );
        courseEntity.setCredits( course.getCredits() );
        courseEntity.setModality( courseModalityToCourseModality( course.getModality() ) );
        courseEntity.setDuration( course.getDuration() );
        courseEntity.setTheoreticalHours( course.getTheoreticalHours() );
        courseEntity.setPracticalHours( course.getPracticalHours() );
        courseEntity.setTotalHours( course.getTotalHours() );
        courseEntity.setCourseType( courseTypeToCourseTypeEntity( course.getCourseType() ) );
        courseEntity.setPlan( planToPlanEntity( course.getPlan() ) );
        courseEntity.setIsActive( course.getIsActive() );

        return courseEntity;
    }

    @Override
    public Course toDomain(CourseEntity entity) {
        if ( entity == null ) {
            return null;
        }

        Course course = new Course();

        course.setIdCourse( entity.getIdCourse() );
        course.setName( entity.getName() );
        course.setCode( entity.getCode() );
        course.setDescription( entity.getDescription() );
        course.setCredits( entity.getCredits() );
        course.setModality( courseModalityToCourseModality1( entity.getModality() ) );
        course.setDuration( entity.getDuration() );
        course.setTheoreticalHours( entity.getTheoreticalHours() );
        course.setPracticalHours( entity.getPracticalHours() );
        course.setTotalHours( entity.getTotalHours() );
        course.setCourseType( courseTypeEntityToCourseType( entity.getCourseType() ) );
        course.setPlan( planEntityToPlan( entity.getPlan() ) );
        course.setIsActive( entity.getIsActive() );

        return course;
    }

    @Override
    public List<Course> toDomainList(List<CourseEntity> entities) {
        if ( entities == null ) {
            return null;
        }

        List<Course> list = new ArrayList<Course>( entities.size() );
        for ( CourseEntity courseEntity : entities ) {
            list.add( toDomain( courseEntity ) );
        }

        return list;
    }

    protected CourseEntity.CourseModality courseModalityToCourseModality(Course.CourseModality courseModality) {
        if ( courseModality == null ) {
            return null;
        }

        CourseEntity.CourseModality courseModality1;

        switch ( courseModality ) {
            case PRESENCIAL: courseModality1 = CourseEntity.CourseModality.PRESENCIAL;
            break;
            case VIRTUAL: courseModality1 = CourseEntity.CourseModality.VIRTUAL;
            break;
            case SEMIPRESENCIAL: courseModality1 = CourseEntity.CourseModality.SEMIPRESENCIAL;
            break;
            case HÍBRIDO: courseModality1 = CourseEntity.CourseModality.HÍBRIDO;
            break;
            default: throw new IllegalArgumentException( "Unexpected enum constant: " + courseModality );
        }

        return courseModality1;
    }

    protected CourseTypeEntity courseTypeToCourseTypeEntity(CourseType courseType) {
        if ( courseType == null ) {
            return null;
        }

        CourseTypeEntity courseTypeEntity = new CourseTypeEntity();

        courseTypeEntity.setIdCourseType( courseType.getIdCourseType() );
        courseTypeEntity.setName( courseType.getName() );

        return courseTypeEntity;
    }

    protected PlanEntity planToPlanEntity(Plan plan) {
        if ( plan == null ) {
            return null;
        }

        PlanEntity planEntity = new PlanEntity();

        planEntity.setIdPlan( plan.getIdPlan() );
        planEntity.setName( plan.getName() );

        return planEntity;
    }

    protected Course.CourseModality courseModalityToCourseModality1(CourseEntity.CourseModality courseModality) {
        if ( courseModality == null ) {
            return null;
        }

        Course.CourseModality courseModality1;

        switch ( courseModality ) {
            case PRESENCIAL: courseModality1 = Course.CourseModality.PRESENCIAL;
            break;
            case VIRTUAL: courseModality1 = Course.CourseModality.VIRTUAL;
            break;
            case SEMIPRESENCIAL: courseModality1 = Course.CourseModality.SEMIPRESENCIAL;
            break;
            case HÍBRIDO: courseModality1 = Course.CourseModality.HÍBRIDO;
            break;
            default: throw new IllegalArgumentException( "Unexpected enum constant: " + courseModality );
        }

        return courseModality1;
    }

    protected CourseType courseTypeEntityToCourseType(CourseTypeEntity courseTypeEntity) {
        if ( courseTypeEntity == null ) {
            return null;
        }

        CourseType courseType = new CourseType();

        courseType.setIdCourseType( courseTypeEntity.getIdCourseType() );
        courseType.setName( courseTypeEntity.getName() );

        return courseType;
    }

    protected Plan planEntityToPlan(PlanEntity planEntity) {
        if ( planEntity == null ) {
            return null;
        }

        Plan plan = new Plan();

        plan.setIdPlan( planEntity.getIdPlan() );
        plan.setName( planEntity.getName() );

        return plan;
    }
}
