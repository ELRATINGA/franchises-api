package com.example.franchises.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.example.franchises.dto.HighestStockResponse;
import com.example.franchises.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying
    @Transactional
    @Query("DELETE FROM Product p WHERE p.idProduct = :idProduct AND p.location.idLocation = :idLocation")
    int deleteProductFromLocation(@Param("idProduct") Long idProduct, @Param("idLocation") Long idLocation);

    @Query(value = """
                SELECT t.id_product AS idProduct,
                       t.product_name AS productName,
                       t.stock AS stock,
                       t.id_location AS idLocation,
                       t.location_name AS locationName
                FROM (
                    SELECT p.id_product,
                           p.name AS product_name,
                           p.stock,
                           l.id_location,
                           l.name AS location_name,
                           ROW_NUMBER() OVER (PARTITION BY p.id_location ORDER BY p.stock DESC, p.id_product ASC) AS rn
                    FROM product p
                    JOIN location l ON p.id_location = l.id_location
                    WHERE l.id_franchise = :franchiseId
                ) t
                WHERE t.rn = 1
            """, nativeQuery = true)
    List<HighestStockResponse> findProductHighestStockByFranchise(@Param("franchiseId") Long franchiseId);
}