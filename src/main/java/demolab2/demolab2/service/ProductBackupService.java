package demolab2.demolab2.service;

import org.springframework.stereotype.Service;

import demolab2.demolab2.dto.ProductDTO;
import demolab2.demolab2.model.ProductDb;
import demolab2.demolab2.repository.ProductDbRepository;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductBackupService {

    private final ProductDbRepository repository;

    public ProductBackupService(ProductDbRepository repository) {
        this.repository = repository;
    }

    public ProductDTO getProductDtoInfo(Long id) {

        log.info("Đang tìm sản phẩm có ID: {}", id);

        ProductDb product = repository.findById(id)
                .orElseThrow(() -> {

                    log.error("Không tìm thấy sản phẩm ID: {}", id);

                    return new RuntimeException(
                            "Sản phẩm không tồn tại");
                });

        ProductDTO dto = new ProductDTO();

        dto.setName(product.getName());

        dto.setPrice(product.getPrice());

        log.info("Đã chuyển Product -> DTO thành công");

        return dto;
    }
}