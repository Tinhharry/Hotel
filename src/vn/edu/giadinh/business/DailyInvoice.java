package vn.edu.giadinh.business;

import java.time.LocalDate;

public class DailyInvoice extends Invoice {
    private int days;

    public DailyInvoice(String id, LocalDate invoiceDate, String customerName, String roomCode, double unitPrice, int days) {
        super(id, invoiceDate, customerName, roomCode, unitPrice);
        this.days = days;
    }

    @Override
    public double calculateTotal() {
        return (days > 30) ? unitPrice * days * 0.9 : unitPrice * days;
    }

    public int getDays() { return days; }
    public void setDays(int days) { this.days = days; }
}
