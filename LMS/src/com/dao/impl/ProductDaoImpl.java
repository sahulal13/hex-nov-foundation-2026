package com.dao.impl;


import com.dao.ProductDao;
import com.dto.ProductDto;
import com.repository.AdminRepository;

import java.util.List;

public class ProductDaoImpl implements ProductDao {

    AdminRepository adminRepository = new AdminRepository();
    @Override
    public List<ProductDto> getProductInfo() {
        return adminRepository.getProductInfo();
    }
}
