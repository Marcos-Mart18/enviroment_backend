package pe.edu.upeu.gestionambientes.modules.inventory.domain.exception;

public class CategoryResourceNotFoundException extends RuntimeException {
    public CategoryResourceNotFoundException(Long id) {
        super("CategoryResource not found with id=" + id);
    }
}
