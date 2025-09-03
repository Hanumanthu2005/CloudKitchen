package com.hanu.CloudKitchen.Service;

import com.hanu.CloudKitchen.Dao.ProductDao;
import com.hanu.CloudKitchen.Data.Products;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductDao productDao;

    public List<Products> getAll() {
        return productDao.findAll();
    }

}
