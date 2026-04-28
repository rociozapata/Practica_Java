package rocio.almacen.dto.request.product;

public class ProductRequest {
    private String name;
    private Double price;
    private Integer stock;

    //constructor vacio
    public ProductRequest() {}

    //constructor completo. id se autogenera
    public ProductRequest(String name, Double price, Integer stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    //getters (los setters no sirven porq la info viene del cliente)

    public String getName(){return name;}

    public Double getPrice(){return price;}

    public Integer getStock(){return stock;}

}