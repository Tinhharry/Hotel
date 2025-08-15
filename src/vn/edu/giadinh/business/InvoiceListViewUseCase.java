package vn.edu.giadinh.business;
import vn.edu.giadinh.presentation.InvoiceViewModel;
import vn.edu.giadinh.persistence.InvoiceDTO;
import vn.edu.giadinh.persistence.InvoiceGateway;
import java.time.LocalDate;

import java.util.*;

public class InvoiceListViewUseCase {
    private final InvoiceGateway dao;
    private final InvoiceViewModel model;

    public InvoiceListViewUseCase(InvoiceGateway dao, InvoiceViewModel model) {
        this.dao = dao;
        this.model = model;
    }

    public void loadInvoices() {
        List<InvoiceDTO> rawList = dao.getAll();
        List<Invoice> invoiceEntities = new ArrayList<>();

        for (InvoiceDTO dto : rawList) {
            LocalDate invoiceDate = dto.getDate().toLocalDate();
            String type = dto.getType().toLowerCase();

            Invoice invoice;

            if (type.equals("giờ") || type.equals("hourly")) {
                invoice = new HourlyInvoice(
                    dto.getId(),
                    invoiceDate,
                    dto.getCustomerName(),
                    dto.getRoomCode(),
                    dto.getUnitPrice(),
                    dto.getQuantity()
                );
            } else if (type.equals("ngày") || type.equals("daily")) {
                invoice = new DailyInvoice(
                    dto.getId(),
                    invoiceDate,
                    dto.getCustomerName(),
                    dto.getRoomCode(),
                    dto.getUnitPrice(),
                    dto.getQuantity()
                );
            } else {
                throw new IllegalArgumentException("Unknown invoice type: " + dto.getType());
            }

            invoiceEntities.add(invoice);
        }

        model.setInvoices(invoiceEntities);
    }



}
