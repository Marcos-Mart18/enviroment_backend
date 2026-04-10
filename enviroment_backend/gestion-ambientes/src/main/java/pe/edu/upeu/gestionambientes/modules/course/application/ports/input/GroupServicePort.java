package pe.edu.upeu.gestionambientes.modules.course.application.ports.input;

import pe.edu.upeu.gestionambientes.modules.course.domain.model.Group;

import java.util.List;

public interface GroupServicePort {
    Group findById(Long id);
    List<Group> findAll();
    Group save(Group group);
    Group update(Long id, Group group);
    void deleteById(Long id);
}
