package vn.edu.giadinh.business;

import java.time.LocalDate;

public class HourlyInvoice extends Invoice {
    private int hours;

    public HourlyInvoice(String id, LocalDate invoiceDate, String customerName, String roomCode, double unitPrice, int hours) {
        super(id, invoiceDate, customerName, roomCode, unitPrice);
        this.hours = hours;
    }

    @Override
    public double calculateTotal() {
        return unitPrice * hours;
    }

    public int getHours() { return hours; }
    public void setHours(int hours) { this.hours = hours; }
}
