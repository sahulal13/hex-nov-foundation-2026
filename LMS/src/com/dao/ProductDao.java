package com.dao;


import com.dto.ProductDto;

import java.util.List;

public interface ProductDao {
    List<ProductDto> getProductInfo();
}
