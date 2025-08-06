package com.crudApp.Service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.crudApp.Entity.CategoriesEntity;
import com.crudApp.Repository.CategoriesRepository;

@Service
public class CategoriesService {
	
	@Autowired
	private CategoriesRepository repo;
	
	   public Page<CategoriesEntity> getAllCategories(int page) {
	        return repo.findAll(PageRequest.of(page, 3));
	    }
	
	public CategoriesEntity saveCategories(CategoriesEntity c) {
		return repo.save(c);
	}
	
	public Optional<CategoriesEntity> getById(Long id){
		return repo.findById(id);
	}
	
	public void delete(Long id) {
		repo.deleteById(id);
	}

}