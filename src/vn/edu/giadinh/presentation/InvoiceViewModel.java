package vn.edu.giadinh.presentation;
import vn.edu.giadinh.business.Invoice;
import vn.edu.giadinh.business.HourlyInvoice; // Nếu dùng lớp này
import java.util.*;
import java.time.format.DateTimeFormatter;

public class InvoiceViewModel extends Publisher {
    private List<InvoiceViewItem> invoices = new ArrayList<>();
    private List<Invoice> rawInvoices = new ArrayList<>(); // 👈 Thêm để lưu gốc

    public void setInvoices(List<Invoice> entities) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        invoices.clear();
        rawInvoices.clear();

        for (Invoice invoice : entities) {
            InvoiceViewItem item = new InvoiceViewItem();
            item.id = invoice.getId();
            item.date = invoice.getInvoiceDate().format(formatter);
            item.name = invoice.getCustomerName();
            item.room = invoice.getRoomCode();
            item.type = (invoice instanceof HourlyInvoice) ? "Giờ" : "Ngày";
            item.total = invoice.calculateTotal();
            invoices.add(item);
            rawInvoices.add(invoice); // 👈 Lưu lại
        }

        notifySubscribers();
    }

    public List<InvoiceViewItem> getInvoices() {
        return invoices;
    }

    public List<Invoice> getAllInvoices() { // ✅ THÊM HÀM NÀY
        return rawInvoices;
    }
}
