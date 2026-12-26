package dz.usthb.stock.model;

import java.time.LocalDateTime;

public record StockMovement(int productId, String productName, MovementType type,
                            MovementReason reason, int quantity, LocalDateTime date) { }
