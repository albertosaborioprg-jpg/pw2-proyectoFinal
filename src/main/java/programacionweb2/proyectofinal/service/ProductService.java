package programacionweb2.proyectofinal.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import programacionweb2.proyectofinal.data.Product;
import programacionweb2.proyectofinal.repository.ProductRepository;

@Slf4j
@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Iterable<Product> getAllProducts() {
        return productRepository.findAll();
    }

}
