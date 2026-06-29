package demolab2.demolab2.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import demolab2.demolab2.model.Product;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final List<Product> productList = new ArrayList<>();

    public ProductController() {
        productList.add(
                new Product(1L, "Laptop Acer Nitro", 18500000.0));

        productList.add(
                new Product(2L, "Chuột Logitech G102", 400000.0));
    }

    // GET ALL
    @GetMapping
    public List<Product> getAllProducts() {
        return productList;
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {

        for (Product product : productList) {
            if (product.getId().equals(id)) {
                return product;
            }
        }

        return null;
    }

    // POST
    @PostMapping
    public ResponseEntity<Product> createProduct(
            @RequestBody Product product) {

        productList.add(product);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(product);
    }

    // PUT
    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product updatedProduct) {

        for (Product product : productList) {

            if (product.getId().equals(id)) {

                product.setName(updatedProduct.getName());
                product.setPrice(updatedProduct.getPrice());

                return product;
            }
        }

        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {

        for (Product product : productList) {

            if (product.getId().equals(id)) {

                productList.remove(product);

                return "Delete Success";
            }
        }

        return "Product Not Found";
    }

    // TOP N PRODUCTS
    @GetMapping("/top")
    public List<Product> getTopProducts(
            @RequestParam(defaultValue = "5") int n) {

        List<Product> sortedProducts =
                new ArrayList<>(productList);

        sortedProducts.sort(
                (p1, p2) ->
                        Double.compare(
                                p2.getPrice(),
                                p1.getPrice()));

        if (n > sortedProducts.size()) {
            n = sortedProducts.size();
        }

        return sortedProducts.subList(0, n);
    }

    // STATISTICS
    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {

        Map<String, Object> stats =
                new HashMap<>();

        int totalProducts = productList.size();

        double averagePrice = productList.stream()
                .mapToDouble(Product::getPrice)
                .average()
                .orElse(0);

        double maxPrice = productList.stream()
                .mapToDouble(Product::getPrice)
                .max()
                .orElse(0);

        double minPrice = productList.stream()
                .mapToDouble(Product::getPrice)
                .min()
                .orElse(0);

        stats.put("totalProducts", totalProducts);
        stats.put("averagePrice", averagePrice);
        stats.put("maxPrice", maxPrice);
        stats.put("minPrice", minPrice);

        return stats;
    }
}