package vn.edu.giadinh.business;

import vn.edu.giadinh.persistence.InvoiceDTO;

import java.time.LocalDate;

public class InvoiceFactory {
    public static Invoice createInvoice(InvoiceDTO dto) {
        LocalDate localDate = dto.getDate().toLocalDate();
        String type = dto.getType().toLowerCase();

        switch (type) {
            case "daily":
            case "ngày":
                return new DailyInvoice(dto.getId(), localDate, dto.getCustomerName(), dto.getRoomCode(), dto.getUnitPrice(), dto.getQuantity());
            case "hourly":
            case "giờ":
                return new HourlyInvoice(dto.getId(), localDate, dto.getCustomerName(), dto.getRoomCode(), dto.getUnitPrice(), dto.getQuantity());
            default:
                throw new IllegalArgumentException("Unknown invoice type: " + dto.getType());
        }
    }
}
