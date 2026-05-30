package co.edu.udec.inventario.domain;

import co.edu.udec.inventario.domain.model.Article;
import co.edu.udec.inventario.domain.valueobjects.Dimensions;
import co.edu.udec.inventario.domain.exceptions.ArticleException;
import co.edu.udec.inventario.domain.factory.ArticleFactory;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class ArticleDomainTest {

    @Test
    void debeCrearArticleValidoConFactory() {
        Article article = ArticleFactory.createStandardArticle("A1", "Mesa", 1.2, 0.8, 120000);
        assertThat(article.getName()).isEqualTo("Mesa");
        assertThat(article.getDimensions().widthMeters()).isEqualTo(1.2);
    }

    @Test
    void debeFallarConDimensionesInvalidas() {
        assertThatThrownBy(() -> new Dimensions(-1.0, 2.0))
                .isInstanceOf(ArticleException.class)
                .hasMessageContaining("Las dimensiones deben ser mayores a cero.");
    }

    @Test
    void debeFallarCuandoPrecioEsNegativo() {
        assertThatThrownBy(() -> ArticleFactory.createStandardArticle("A2", "Silla", 0.5, 0.5, -5000))
                .isInstanceOf(ArticleException.class);
    }
}