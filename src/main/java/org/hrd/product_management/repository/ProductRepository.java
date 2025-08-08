package org.hrd.product_management.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hrd.product_management.exception.NotFoundExceptionHandler;
import org.hrd.product_management.model.dto.request.ProductRequest;
import org.hrd.product_management.model.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.List;

@Transactional
@RequiredArgsConstructor
@Repository
public class ProductRepository {

    @PersistenceContext
    private EntityManager em;

    public Product save(Product product) {
        em.persist(product);
        return product;
    }

    public Product findProductById(Long id) {
        return em.find(Product.class, id);
    }

    public int findProductTotalCount() {
        Long count = em.createQuery("SELECT COUNT(p) FROM Product p", Long.class).getSingleResult();
        return count.intValue();
    }

    public List<Product> findPaginatedProductList(int offset, Integer size) {
        return em.createQuery("SELECT p FROM Product p ORDER BY p.id", Product.class)
                .setFirstResult(offset)
                .setMaxResults(size)
                .getResultList();
    }

    public Product updateProductById(Long id, ProductRequest productRequest) {

        Product product = em.find(Product.class, id);
        if(product == null) {
            throw new NotFoundExceptionHandler("Product with id " + id + " is not found");
        }
        Product updatedProduct = Product.builder()
                .id(product.getId())
                .name(productRequest.getName())
                .price(productRequest.getPrice())
                .quantity(productRequest.getQuantity())
                .build();

        em.detach(updatedProduct);
        em.merge(updatedProduct);
        return updatedProduct;
    }

    public Product deleteProductById(Long id) {

        Product product = em.find(Product.class, id);
        if(product == null) {
            throw new NotFoundExceptionHandler("Product with id " + id + " is not found");
        }
        em.remove(product);

        return product;
    }

    public List<Product> findProductByName(String name) {
        return em.createNativeQuery("SELECT * FROM products WHERE name ILIKE CONCAT('%', :name, '%')", Product.class)
                .setParameter("name", name)
                .getResultList();
    }

    public List<Product> findLowStockProductsByQuantity(Long quantity) {
        return em.createQuery("SELECT p FROM Product p WHERE p.quantity < :quantity", Product.class)
                .setParameter("quantity", quantity)
                .getResultList();
    }
}
