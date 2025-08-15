package vn.edu.giadinh.persistence.OpenAverageInvoiceForm;

import vn.edu.giadinh.persistence.OpenAverageInvoiceForm.AverageDTO;
import vn.edu.giadinh.persistence.InvoiceDTO;
import vn.edu.giadinh.persistence.MockInvoiceListViewDAO;

import java.util.List;
import java.util.Calendar;

public class OpenAverageInvoiceFormDAO implements OpenAverageInvoiceFormGateway {

    private List<InvoiceDTO> invoices;

    public OpenAverageInvoiceFormDAO(MockInvoiceListViewDAO invoiceDAO) {
        this.invoices = invoiceDAO.getInvoices(); // lấy danh sách hóa đơn từ MockInvoiceListViewDAO
    }

    @Override
    public AverageDTO getAverageData(int month, int year) {
        double totalAmount = 0;
        int totalInvoices = 0;

        for (InvoiceDTO invoice : invoices) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(invoice.getDate()); // invoice.getDate() là java.sql.Date
            int monthInvoice = cal.get(Calendar.MONTH) + 1;
            int yearInvoice = cal.get(Calendar.YEAR);

            if (monthInvoice == month && yearInvoice == year) {
                double totalInvoice = invoice.getUnitPrice() * invoice.getQuantity(); 
                totalAmount += totalInvoice;
                totalInvoices++;
            }
        }

        double averageAmount = totalInvoices > 0 ? totalAmount / totalInvoices : 0;
        return new AverageDTO(month, year, averageAmount, totalAmount, totalInvoices);
    }
}
