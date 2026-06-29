package demolab2.demolab2.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import demolab2.demolab2.model.ProductDb;
import demolab2.demolab2.service.ProductDbService;
import jakarta.validation.Valid;
import demolab2.demolab2.dto.ProductDTO;
import demolab2.demolab2.service.ProductBackupService;

@RestController

@RequestMapping("/db/products")
public class ProductDbController {

    private final ProductDbService productDbService;
    private final ProductBackupService productBackupService;

    public ProductDbController(
            ProductDbService productDbService,
            ProductBackupService productBackupService) {

        this.productDbService = productDbService;
        this.productBackupService = productBackupService;
    }

    @GetMapping
    public ResponseEntity<List<ProductDb>> getProducts() {
        return ResponseEntity.ok(
                productDbService.getAllProducts());
    }

    @PostMapping
    public ResponseEntity<ProductDb> saveProduct(

            @Valid @RequestBody ProductDb product) {

        return ResponseEntity.ok(
                productDbService.addProduct(product));
    }

    @GetMapping("/page")
    public ResponseEntity<?> getProductsPage(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "id") String sortBy) {

        return ResponseEntity.ok(
                productDbService.getProductsWithPagination(
                        page,
                        size,
                        sortBy));
    }

    @GetMapping("/dto/{id}")
    public ResponseEntity<ProductDTO> getProductDTO(

            @PathVariable Long id) {

        return ResponseEntity.ok(
                productBackupService.getProductDtoInfo(id));
    }
}