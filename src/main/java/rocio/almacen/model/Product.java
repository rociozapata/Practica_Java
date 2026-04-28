package rocio.almacen.model;

import jakarta.persistence.*;
import rocio.almacen.dto.request.product.ProductRequest;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false)
    String name;

    @Column(nullable = false)
    Double price;

    @Column(nullable = false)
    Integer stock;

    //constructor vacio
    public Product(){}

    //constructor completo
    public Product(Long id, String name, Double price, Integer stock){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    //getters  y setters

    public Long getId() {return id;}
    public void setName(String name){this.name = name;}
    public String getName(){return name;}
    public void setPrice(Double price){this.price = price;}
    public Double getPrice(){return price;}
    public void setStock(Integer stock){this.stock = stock;}
    public Integer getStock(){return stock;}


}
