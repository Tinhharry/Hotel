package vn.edu.giadinh.presentation.OpenAverageInvoiceForm;

import vn.edu.giadinh.persistence.OpenAverageInvoiceForm.AverageDTO;
import java.util.ArrayList;
import java.util.List;

public class OpenAverageInvoiceFormModel {
    private List<AverageDTO> averageItems = new ArrayList<>();

    // Chỉ quản lý dữ liệu
    public void addAverageItem(AverageDTO item) {
        averageItems.add(item);
    }

    public List<AverageDTO> getAverageItems() {
        return averageItems;
    }
}
