package demolab2.demolab2.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import demolab2.demolab2.model.ProductDb;
import demolab2.demolab2.repository.ProductDbRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Service
public class ProductDbService {

    private final ProductDbRepository productDbRepository;

    public ProductDbService(ProductDbRepository productDbRepository) {
        this.productDbRepository = productDbRepository;
    }

    public List<ProductDb> getAllProducts() {
        return productDbRepository.findAll();
    }

    public Optional<ProductDb> getProductById(Long id) {
        return productDbRepository.findById(id);
    }

    public ProductDb addProduct(ProductDb product) {
        return productDbRepository.save(product);
    }

    public Page<ProductDb> getProductsWithPagination(int page,int size,String sortBy) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending());

        return productDbRepository.findAll(pageable);
    }
}