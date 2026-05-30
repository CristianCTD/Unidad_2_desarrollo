package co.edu.udec.inventario.domain.model;
import co.edu.udec.inventario.domain.exceptions.ArticleException;
import co.edu.udec.inventario.domain.valueobjects.Dimensions;
import co.edu.udec.inventario.domain.enums.InsuranceStatus;

public class Article {
    private final String id;
    private String name;
    private Dimensions dimensions;
    private double price;
    private InsuranceStatus insuranceStatus;

    public Article(String id, String name, Dimensions dimensions, double price, InsuranceStatus insuranceStatus) {
        if (id == null || id.isBlank()) throw new ArticleException("El ID no puede estar vacío.");
        if (name == null || name.isBlank()) throw new ArticleException("El nombre no puede estar vacío.");
        if (price < 0) throw new ArticleException("El precio no puede ser negativo.");
        this.id = id;
        this.name = name;
        this.dimensions = dimensions;
        this.price = price;
        this.insuranceStatus = insuranceStatus;
    }
    public void updatePrice(double newPrice) {
        if (newPrice < 0) throw new ArticleException("El precio nuevo no puede ser negativo.");
        this.price = newPrice;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public Dimensions getDimensions() { return dimensions; }
    public double getPrice() { return price; }
    public InsuranceStatus getInsuranceStatus() { return insuranceStatus; }
}