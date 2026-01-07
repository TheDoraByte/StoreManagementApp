package model;

import java.sql.Timestamp;

public class Sale {
    private int saleId;
    private int productId;
    private int quantity;
    private double total;
    private Timestamp date;

    public Sale(int saleId, int productId, int quantity, double total, Timestamp date) {
        this.saleId = saleId;
        this.productId = productId;
        this.quantity = quantity;
        this.total = total;
        this.date = date;
    }

    public int getSaleId() { return saleId; }
    public int getProductId() { return productId; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return total; }
    public Timestamp getDate() { return date; }
}
