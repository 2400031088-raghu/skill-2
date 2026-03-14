package service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import entity.Product;
import repository.ProductRepository;

import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    // INSERT
    public Product saveProduct(Product p){
        return repo.save(p);
    }

    // RETRIEVE
    public Product getProduct(Long id){
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    public Product updateProduct(Long id, double price, int quantity){
        Product p = repo.findById(id).orElse(null);
        if(p != null){
            p.setPrice(price);
            p.setQuantity(quantity);
            return repo.save(p);
        }
        return null;
    }

    // DELETE
    public void deleteProduct(Long id){
        repo.deleteById(id);
    }
}