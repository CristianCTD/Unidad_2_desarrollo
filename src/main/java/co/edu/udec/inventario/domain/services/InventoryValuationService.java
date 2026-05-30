package co.edu.udec.inventario.domain.services;
import co.edu.udec.inventario.domain.model.Article;
import java.util.List;

public class InventoryValuationService {
    public double calculateTotalValue(List<Article> articles) {
        if (articles == null) return 0.0;
        return articles.stream().mapToDouble(Article::getPrice).sum();
    }
}