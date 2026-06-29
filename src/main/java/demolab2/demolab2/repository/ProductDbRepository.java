package demolab2.demolab2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import demolab2.demolab2.model.ProductDb;

@Repository
public interface ProductDbRepository
        extends JpaRepository<ProductDb, Long> {

    List<ProductDb> findByName(String name);

    List<ProductDb> findByPriceGreaterThan(Double price);
}