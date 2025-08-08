package org.hrd.product_management.model.dto.response;

import lombok.*;
import org.hrd.product_management.model.entity.Product;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponseListProduct {
    private List<Product> items;
    private PaginationResponse pagination;
}
