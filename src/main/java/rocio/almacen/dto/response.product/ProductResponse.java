package rocio.almacen.dto.response.product;


public class ProductResponse {
    private Long id;
    private String name;
    private Double price;
    private Integer stock;

    public ProductResponse(){}

    public ProductResponse(Long id, String name, Double price, Integer stock){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // solo setters en los response
    public void setId(Long id){this.id = id;}
    public void setName(String name){this.name = name;}
    public void setPrice(Double price){this.price = price;}
    public void setStock(Integer stock){this.stock = stock;}
}
