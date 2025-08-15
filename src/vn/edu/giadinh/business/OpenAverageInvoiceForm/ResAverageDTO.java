package vn.edu.giadinh.business.OpenAverageInvoiceForm;

public class ResAverageDTO {
    private int month;
    private int year;
    private double averageAmount;
    private double totalAmount;
    private int totalInvoices;

    public ResAverageDTO(int month, int year, double averageAmount, double totalAmount, int totalInvoices) {
        this.month = month;
        this.year = year;
        this.averageAmount = averageAmount;
        this.totalAmount = totalAmount;
        this.totalInvoices = totalInvoices;
    }

    public int getMonth() { return month; }
    public int getYear() { return year; }
    public double getAverageAmount() { return averageAmount; }
    public double getTotalAmount() { return totalAmount; }
    public int getTotalInvoices() { return totalInvoices; }
}
