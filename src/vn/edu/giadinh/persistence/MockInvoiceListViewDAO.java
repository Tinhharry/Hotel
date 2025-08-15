package vn.edu.giadinh.persistence;

import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class MockInvoiceListViewDAO implements InvoiceGateway {

    private Map<String, InvoiceDTO> map = new HashMap<>();

    public MockInvoiceListViewDAO() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            InvoiceDTO dto1 = new InvoiceDTO();
            dto1.setId("HD001");
            dto1.setCustomerName("Nguyễn Văn A");
            dto1.setDate(new Date(sdf.parse("2025-08-01").getTime()));
            dto1.setRoomCode("P101");
            dto1.setType("daily");
            dto1.setUnitPrice(1000000);
            dto1.setQuantity(10);

            InvoiceDTO dto2 = new InvoiceDTO();
            dto2.setId("HD002");
            dto2.setCustomerName("Trần Thị B");
            dto2.setDate(new Date(sdf.parse("2025-08-02").getTime()));
            dto2.setRoomCode("P102");
            dto2.setType("hourly");
            dto2.setUnitPrice(200000);
            dto2.setQuantity(5);

            map.put(dto1.getId(), dto1);
            map.put(dto2.getId(), dto2);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    // Trả về danh sách hóa đơn
    public List<InvoiceDTO> getInvoices() {
        return new ArrayList<>(map.values());
    }

    @Override
    public List<InvoiceDTO> getAll() {
        return new ArrayList<>(map.values());
    }

    // Thêm hóa đơn mới
    public void addInvoice(InvoiceDTO invoice) {
        map.put(invoice.getId(), invoice);
    }
}
