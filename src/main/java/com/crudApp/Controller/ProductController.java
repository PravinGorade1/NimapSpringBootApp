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
import com.crudApp.Entity.ProductEntity;
import com.crudApp.Service.CategoriesService;
import com.crudApp.Service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoriesService categoryService;

    @GetMapping("/getAllProduct")
    public Object getAllProduct(@RequestParam(defaultValue = "0") int page) {
        return productService.getAllProduct(page);
    }

    @PostMapping("/saveProduct")
    public ProductEntity saveProduct(@RequestBody ProductEntity product) {
        Long catId = product.getCategory().getId();
        CategoriesEntity category = categoryService.getById(catId).orElseThrow();
        product.setCategory(category);
        return productService.saveProduct(product);
    }

    @GetMapping("/getProductbyid/{id}")
    public Optional<ProductEntity> getById(@PathVariable Long id) {
        return productService.getById(id);
    }

    @PutMapping("/updateProductbyid/{id}")
    public ProductEntity update(@PathVariable Long id, @RequestBody ProductEntity updated) {
        ProductEntity prod = productService.getById(id).orElseThrow();
        prod.setName(updated.getName());
        prod.setPrice(updated.getPrice());
        CategoriesEntity category = categoryService.getById(updated.getCategory().getId()).orElseThrow();
        prod.setCategory(category);
        return productService.saveProduct(prod);
    }

    @DeleteMapping("/deleteProductById/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }
}
