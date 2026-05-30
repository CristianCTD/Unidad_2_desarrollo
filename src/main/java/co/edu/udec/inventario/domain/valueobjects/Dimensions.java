package co.edu.udec.inventario.domain.valueobjects;
import co.edu.udec.inventario.domain.exceptions.ArticleException;
public record Dimensions(double widthMeters, double heightMeters) {
    public Dimensions {
        if (widthMeters <= 0 || heightMeters <= 0) {
            throw new ArticleException("Las dimensiones deben ser mayores a cero.");
        }
    }
}