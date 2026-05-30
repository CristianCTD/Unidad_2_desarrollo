package co.edu.udec.inventario.domain.factory;
import co.edu.udec.inventario.domain.model.Article;
import co.edu.udec.inventario.domain.valueobjects.Dimensions;
import co.edu.udec.inventario.domain.enums.InsuranceStatus;

public class ArticleFactory {
    public static Article createStandardArticle(String id, String name, double width, double height, double price) {
        Dimensions dims = new Dimensions(width, height);
        return new Article(id, name, dims, price, InsuranceStatus.PENDING);
    }
}