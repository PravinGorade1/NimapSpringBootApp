package com.crudApp.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.crudApp.Entity.CategoriesEntity;
import com.crudApp.Service.CategoriesService;

@RestController
@RequestMapping("/categories")
public class CategoriesController {

    @Autowired
    private CategoriesService service;

    @GetMapping("/getAllCategories")
    public Object getAll(@RequestParam(defaultValue = "0") int page) {
        return service.getAllCategories(page);
    }

    @PostMapping("/saveCategories")
    public CategoriesEntity save(@RequestBody CategoriesEntity categories) {
        return service.saveCategories(categories);
    }

    @GetMapping("/getCategories/{id}")
    public Optional<CategoriesEntity> getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/updateCategories/{id}")
    public CategoriesEntity update(@PathVariable Long id, @RequestBody CategoriesEntity updated) {
        CategoriesEntity cat = service.getById(id).orElseThrow();
        cat.setName(updated.getName());
        return service.saveCategories(cat);
    }

    @DeleteMapping("/deleteCategories/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
