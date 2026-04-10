package pe.edu.upeu.gestionambientes.modules.inventory.application.ports.output;

import org.springframework.web.multipart.MultipartFile;

public interface CloudinaryPort {
    String uploadImage(MultipartFile file);
    void deleteImage(String publicId);
}
