package vn.edu.giadinh.presentation.OpenAverageInvoiceForm;

public class AverageItem {
    public int month;
    public int year;
    public double averageAmount;
    public double totalAmount;
    public int totalInvoices;

    public AverageItem(int month, int year, double averageAmount, double totalAmount, int totalInvoices) {
        this.month = month;
        this.year = year;
        this.averageAmount = averageAmount;
        this.totalAmount = totalAmount;
        this.totalInvoices = totalInvoices;
    }
}
