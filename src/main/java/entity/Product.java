package entity;

import jakarta.persistence.*;

@Entity
@Table(name="products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // Try AUTO / SEQUENCE also
    private Long id;

    private String name;
    private String description;
    private double price;
    private int quantity;

    public Product() {}

    public Product(String name, String description, double price, int quantity) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }

	public void setQuantity(int quantity2) {
		// TODO Auto-generated method stub
		
	}

    // Getters and Setters
}