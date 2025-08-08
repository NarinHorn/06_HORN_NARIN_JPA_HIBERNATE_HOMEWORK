package org.hrd.product_management.service;

import lombok.RequiredArgsConstructor;
import org.hrd.product_management.exception.NotFoundExceptionHandler;
import org.hrd.product_management.model.dto.request.ProductRequest;
import org.hrd.product_management.model.dto.response.ApiResponseListProduct;
import org.hrd.product_management.model.dto.response.PaginationResponse;
import org.hrd.product_management.model.entity.Product;
import org.hrd.product_management.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product createProduct(ProductRequest productRequest) {

        Product product = Product.builder()
                .name(productRequest.getName())
                .price(productRequest.getPrice())
                .quantity(productRequest.getQuantity())
                .build();

        return productRepository.save(product);
    }

    @Override
    public Product getProductById(Long id) {

        // validate id
        Product product =  productRepository.findProductById(id);

        if(product == null) {
            throw new NotFoundExceptionHandler("Product with id " + id + " is not found");
        }

        return product;
    }

    @Override
    public ApiResponseListProduct getAllProduct(Integer page, Integer size) {
        int offset = (page - 1) * size;
        int totalElements = productRepository.findProductTotalCount();
        List<Product> productList = productRepository.findPaginatedProductList(offset, size);
        int totalPages = (int) Math.ceil((double) totalElements / size);

        PaginationResponse paginationResponse = PaginationResponse.builder()
                .totalElements(totalElements)
                .currentPage(page)
                .pageSize(size)
                .totalPages(totalPages)
                .build();

        return ApiResponseListProduct.builder()
                .items(productList)
                .pagination(paginationResponse)
                .build();
    }

    @Override
    public Product updateProductById(Long id, ProductRequest productRequest) {
        return productRepository.updateProductById(id, productRequest);
    }

    @Override
    public Product deleteProductById(Long id) {
        return productRepository.deleteProductById(id);
    }

    @Override
    public List<Product> getProductByName(String name) {
        return productRepository.findProductByName(name);
    }

    @Override
    public List<Product> getLowStockProductsByQuantity(Long quantity) {
        return productRepository.findLowStockProductsByQuantity(quantity);
    }
}
