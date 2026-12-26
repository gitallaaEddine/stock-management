package dz.usthb.stock.service;

import java.math.BigDecimal;

public record InventorySummary(int products, int categories, int suppliers, long units,
                               long lowStock, long outOfStock, BigDecimal value) { }
