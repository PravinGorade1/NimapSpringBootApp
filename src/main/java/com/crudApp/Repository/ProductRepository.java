package com.crudApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudApp.Entity.ProductEntity;

public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

}
