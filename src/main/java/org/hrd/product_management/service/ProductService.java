package org.hrd.product_management.service;

import jakarta.validation.constraints.Positive;
import org.hrd.product_management.model.dto.request.ProductRequest;
import org.hrd.product_management.model.dto.response.ApiResponseListProduct;
import org.hrd.product_management.model.entity.Product;

import java.util.List;

public interface ProductService {
    Product createProduct(ProductRequest productRequest);

    Product getProductById(Long id);

    ApiResponseListProduct getAllProduct(@Positive Integer page, @Positive Integer size);

    Product updateProductById(Long id, ProductRequest productRequest);

    Product deleteProductById(Long id);

    List<Product> getProductByName(String name);

    List<Product> getLowStockProductsByQuantity(Long quantity);
}
