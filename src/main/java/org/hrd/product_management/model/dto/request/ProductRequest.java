package org.hrd.product_management.model.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {
    @NotBlank(message = "Product Name must not be blank")
    private String name;

    @NotNull(message = "Product Price must not be blank")
    private BigDecimal price;

    @NotNull(message = "Product quantity must not be blank")
    private Integer quantity;
}
