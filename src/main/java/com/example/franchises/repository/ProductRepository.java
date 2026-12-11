package com.example.franchises.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.franchises.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

    Optional<Product> deleteProductTolocation( Long idProduct, Long idLocation ); 

    @Query(value = """
        SELECT t.branch_id AS branchId, t.branch_name AS branchName,
            t.product_id AS productId, t.product_name AS productName, t.stock AS stock
        FROM (
            SELECT b.id AS branch_id, b.name AS branch_name,
                p.id AS product_id, p.name AS product_name, p.stock,
                ROW_NUMBER() OVER (PARTITION BY b.id ORDER BY p.stock DESC, p.id) AS rn
            FROM branch b
            JOIN product p ON p.branch_id = b.id
            WHERE b.franchise_id = :franchiseId
        ) t
        WHERE t.rn = 1
    """, nativeQuery = true)
    List<Product> findProductHighestStockByFranchise(@Param("franchiseId") Long franchiseId);
    
}
