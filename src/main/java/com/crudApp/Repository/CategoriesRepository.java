package com.crudApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudApp.Entity.CategoriesEntity;

public interface CategoriesRepository extends JpaRepository<CategoriesEntity, Long> {

}
