package com.example.franchises.service;

import org.springframework.stereotype.Service;
import com.example.franchises.dto.ProductRequest;
import com.example.franchises.entity.Product;
import com.example.franchises.exception.NotFoundException;
import com.example.franchises.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final LocationService locationService;

    public Product getProductById(Long idProdcut) {

        return productRepository.findById(idProdcut)
                .orElseThrow(() -> new NotFoundException("Product " + idProdcut + " not exist."));
    }

    public void createLocation(Long idlocation, ProductRequest requets) {

        Product product = new Product();

        product.setName(requets.name());
        product.setStock(requets.stock());

        product.setLocation(locationService.getLocationById(idlocation));

        productRepository.save(product);
    }

    public void updateProductName(Long idProduct, ProductRequest requets) {

        Product product = getProductById(idProduct);

        product.setName(requets.name());

        productRepository.save(product);
    }

    public void updateProductStock(Long idProduct, ProductRequest requets) {

        Product product = getProductById(idProduct);

        product.setStock(requets.stock());

        productRepository.save(product);
    }

    public void deleteProduct(Long idLocation, Long idProduct) {
        int deleted = productRepository.deleteProductFromLocation(idProduct, idLocation);
        if (deleted == 0) {
            throw new NotFoundException("Product " + idProduct + " not exist at this location " + idLocation + ".");
        }
    }
}
