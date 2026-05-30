package co.edu.udec.inventario.domain.events;
import java.time.Instant;
public record ArticleCreatedEvent(String articleId, Instant createdAt) {}