package vn.edu.giadinh.persistence;

import java.sql.Date;

public class InvoiceDTO {
    private String id;
    private String customerName;
    private Date date; // java.sql.Date để dùng được toLocalDate()
    private String roomCode;
    private String type;
    private double unitPrice;
    private int quantity;

    // Getters và setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getRoomCode() { return roomCode; }
    public void setRoomCode(String roomCode) { this.roomCode = roomCode; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getTotalAmount() {
        double total = unitPrice * quantity;
        if(type.equalsIgnoreCase("hour")) {
            if(quantity > 24 && quantity < 30) total = unitPrice * 24;
            else if(quantity >= 30) total = 0;
        } else if(type.equalsIgnoreCase("day") && quantity > 7) {
            total = unitPrice * 7 + unitPrice * (quantity - 7) * 0.8;
        }
        return total;
    }
}
