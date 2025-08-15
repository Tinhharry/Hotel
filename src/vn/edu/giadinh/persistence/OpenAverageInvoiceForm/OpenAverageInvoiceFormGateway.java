package vn.edu.giadinh.persistence.OpenAverageInvoiceForm;

public interface OpenAverageInvoiceFormGateway {
    AverageDTO getAverageData(int month, int year);
}
