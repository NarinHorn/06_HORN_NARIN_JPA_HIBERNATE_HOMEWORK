package org.hrd.product_management.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.hrd.product_management.model.dto.response.ApiResponseListProduct;
import org.hrd.product_management.model.entity.Product;
import org.hrd.product_management.model.dto.request.ProductRequest;
import org.hrd.product_management.model.dto.response.ApiResponse;
import org.hrd.product_management.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    @Operation(
            summary = "Create a new product",
            description = "Accepts a product request payload and creates a new product. Returns the created product."
    )
    @PostMapping
    public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody @Valid ProductRequest productRequest) {

        Product product = productService.createProduct(productRequest);

        ApiResponse<Product> response = ApiResponse.<Product>builder()
                .message("Product created successfully")
                .status(HttpStatus.CREATED)
                .payload(product)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Get product by ID",
            description = "Fetches a product using its unique ID. Returns 404 if not found."
    )
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProductById(@PathVariable @Positive Long id) {

        Product product = productService.getProductById(id);

        ApiResponse<Product> response = ApiResponse.<Product>builder()
                .message("Product fetched successfully")
                .status(HttpStatus.OK)
                .payload(product)
                .build();

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Get all products (paginated)",
            description = "Returns a paginated list of all products. Accepts page and size as query parameters."
    )
    @GetMapping
    public ResponseEntity<ApiResponse<ApiResponseListProduct>> getAllProduct(
            @RequestParam(defaultValue = "1") @Positive Integer page,
            @RequestParam(defaultValue = "10") @Positive Integer size) {

        ApiResponseListProduct apiResponseListProduct = productService.getAllProduct(page, size);

        ApiResponse<ApiResponseListProduct> response = ApiResponse.<ApiResponseListProduct>builder()
                .message("Product fetched successfully")
                .status(HttpStatus.OK)
                .payload(apiResponseListProduct)
                .build();

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Update product by ID",
            description = "Updates an existing product with the given ID using the request body. Returns the updated product."
    )
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> updateProductById(@PathVariable @Positive Long id, @RequestBody @Valid ProductRequest productRequest) {

        Product product = productService.updateProductById(id, productRequest);

        ApiResponse<Product> response = ApiResponse.<Product>builder()
                .message("Product updated successfully")
                .status(HttpStatus.OK)
                .payload(product)
                .build();

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Delete product by ID",
            description = "Deletes a product by its ID. Returns HTTP 200 if the product is successfully deleted."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> deleteProductById(@PathVariable @Positive Long id) {

        Product product = productService.deleteProductById(id);

        ApiResponse<Product> response = ApiResponse.<Product>builder()
                .message("Product deleted successfully")
                .status(HttpStatus.OK)
                .payload(product)
                .build();

        return ResponseEntity.ok(response);
    }


    @Operation(
            summary = "Search products by name",
            description = "Returns a list of products that contain the given name (case-insensitive partial match)."
    )
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Product>>> getProductByName(@RequestParam String name) {

        List<Product> productList = productService.getProductByName(name);

        ApiResponse<List<Product>> response = ApiResponse.<List<Product>>builder()
                .message("Products matching name " + name + " fetched successfully")
                .status(HttpStatus.OK)
                .payload(productList)
                .build();

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Get low stock products",
            description = "Returns a list of products with quantity less than the specified threshold."
    )
    @GetMapping("/low-stock")
    public ResponseEntity<ApiResponse<List<Product>>> getLowStockProductsByQuantity(@RequestParam @Positive Long quantity) {

        List<Product> productList = productService.getLowStockProductsByQuantity(quantity);

        ApiResponse<List<Product>> response = ApiResponse.<List<Product>>builder()
                .message("Products with quantity less than " + quantity + " fetched successfully")
                .status(HttpStatus.OK)
                .payload(productList)
                .build();

        return ResponseEntity.ok(response);
    }
}
