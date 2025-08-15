package vn.edu.giadinh.business.OpenAverageInvoiceForm;

import vn.edu.giadinh.persistence.OpenAverageInvoiceForm.AverageDTO;
import vn.edu.giadinh.persistence.OpenAverageInvoiceForm.OpenAverageInvoiceFormGateway;

public class OpenAverageInvoiceFormUseCase {

    private OpenAverageInvoiceFormGateway gateway;

    public OpenAverageInvoiceFormUseCase(OpenAverageInvoiceFormGateway gateway) {
        this.gateway = gateway;
    }

    public AverageDTO calculateAverage(int month, int year) {
        return gateway.getAverageData(month, year);
    }
}
