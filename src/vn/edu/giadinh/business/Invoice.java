package vn.edu.giadinh.business;

import java.time.LocalDate;

public abstract class Invoice {
    protected String id;
    protected LocalDate invoiceDate;
    protected String customerName;
    protected String roomCode;
    protected double unitPrice;

    public Invoice(String id, LocalDate invoiceDate, String customerName, String roomCode, double unitPrice) {
        this.id = id;
        this.invoiceDate = invoiceDate;
        this.customerName = customerName;
        this.roomCode = roomCode;
        this.unitPrice = unitPrice;
    }

    public String getId() { return id; }
    public LocalDate getInvoiceDate() { return invoiceDate; }
    public String getCustomerName() { return customerName; }
    public String getRoomCode() { return roomCode; }
    public double getUnitPrice() { return unitPrice; }

    public abstract double calculateTotal();
}
