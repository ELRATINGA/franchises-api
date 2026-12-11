    package com.example.franchises.service;

    import java.util.List;

    import org.springframework.stereotype.Service;

    import com.example.franchises.dto.FranchiseRequest;
    import com.example.franchises.dto.HighestStockResponse;
    import com.example.franchises.entity.Franchise;
    import com.example.franchises.entity.Product;
    import com.example.franchises.exception.NotFoundException;
    import com.example.franchises.repository.FranchiseRepository;
    import com.example.franchises.repository.ProductRepository;

    import lombok.RequiredArgsConstructor;

    @Service
    @RequiredArgsConstructor
    public class FranchiseService {

        private final FranchiseRepository franchiseRepository;
        private final ProductRepository productRepository;

        public Franchise getFranchiseById( Long idFranchise ) {

            return franchiseRepository.findById(idFranchise)
                .orElseThrow(() -> new NotFoundException("Franchise " + idFranchise + " not exist."));
        }

        public void createFranchise( FranchiseRequest requets ) {

            Franchise franchise = new Franchise();

            franchise.setName(requets.name());

            franchiseRepository.save(franchise);
        }

        public void updateFranchiseName( Long idFranchise, FranchiseRequest requets ) {

            Franchise franchise = getFranchiseById(idFranchise);

            franchise.setName(requets.name());

            franchiseRepository.save(franchise);
        }

        public List<HighestStockResponse> findProductHighestStockByFranchise(Long idFranchise ) {

            return productRepository.findProductHighestStockByFranchise( idFranchise );
        }
    }
