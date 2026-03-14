package controller;


import entity.Product;
import service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product p){
        return service.saveProduct(p);
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable Long id){
        return service.getProduct(id);
    }

    @PutMapping("/update/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestParam double price,
                                 @RequestParam int quantity){
        return service.updateProduct(id, price, quantity);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id){
        service.deleteProduct(id);
        return "Product Deleted";
    }
}