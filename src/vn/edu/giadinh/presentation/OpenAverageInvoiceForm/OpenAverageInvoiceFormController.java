package vn.edu.giadinh.presentation.OpenAverageInvoiceForm;

import vn.edu.giadinh.business.OpenAverageInvoiceForm.OpenAverageInvoiceFormUseCase;
import vn.edu.giadinh.persistence.OpenAverageInvoiceForm.AverageDTO;

public class OpenAverageInvoiceFormController {

    private OpenAverageInvoiceFormUseCase useCase;

    public OpenAverageInvoiceFormController(OpenAverageInvoiceFormModel model, OpenAverageInvoiceFormUseCase useCase) {
        this.useCase = useCase;
    }

    // Chỉ điều phối: nhận input từ View, trả kết quả từ UseCase
    public AverageDTO calculateAverage(int month, int year) {
        return useCase.calculateAverage(month, year);
    }
}
