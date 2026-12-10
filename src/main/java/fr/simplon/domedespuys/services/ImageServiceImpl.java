package fr.simplon.domedespuys.services;

import fr.simplon.domedespuys.dto.ImageDTO;
import fr.simplon.domedespuys.entity.Image;
import fr.simplon.domedespuys.entity.Product;
import fr.simplon.domedespuys.interfaces.IImageService;
import fr.simplon.domedespuys.repository.ImageRepository;
import fr.simplon.domedespuys.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Service
@AllArgsConstructor
public class ImageServiceImpl implements IImageService {
    private ImageRepository imageRepository;
    private ProductRepository productRepository;



    @Override
    public boolean delete(String id) {
        try {
            imageRepository.deleteById(Long.parseLong(id));
            return true;
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public Image create(ImageDTO dto, Product product) {
        Image image = new Image();
        image.setProduct(product);
        image.setIsDefault(dto.isDefault);
        image.setPath(dto.path);
        image.setExtension("png");
        imageRepository.save(image);
        return image;
    }

    public Image upload(Long id, MultipartFile file) {
        Optional<Product> product = productRepository.findById(id);
        Image image = new Image();

        if (product.isPresent()){
            //création de l'image, avec tout le traitement

            //return image;
            image.setPath(fileStorageService.store(file)); // on garde le nom du fichier
            imageRepository.save(image);
            return image;
        }

        return null;
    }
    @Override
    public void flush(){
        imageRepository.flush();
    }
}
