package vn.edu.giadinh.business.OpenAverageInvoiceForm;

public class Average {
    private double totalAmount;
    private int totalInvoices;

    public Average(double totalAmount, int totalInvoices) {
        this.totalAmount = totalAmount;
        this.totalInvoices = totalInvoices;
    }

    public double getAverageAmount() {
        return totalInvoices == 0 ? 0 : totalAmount / totalInvoices;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public int getTotalInvoices() {
        return totalInvoices;
    }
}
