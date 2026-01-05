package co.istad.jbdc.dao;

import co.istad.jbdc.model.Product;


import java.util.List;

public interface ProductDao {
    List<Product> findAll();
}