package vn.edu.giadinh.presentation;

import vn.edu.giadinh.business.OpenAverageInvoiceForm.OpenAverageInvoiceFormUseCase;
import vn.edu.giadinh.persistence.MockInvoiceListViewDAO;
import vn.edu.giadinh.persistence.OpenAverageInvoiceForm.OpenAverageInvoiceFormDAO;
import vn.edu.giadinh.persistence.OpenAverageInvoiceForm.OpenAverageInvoiceFormGateway;
import vn.edu.giadinh.presentation.OpenAverageInvoiceForm.OpenAverageInvoiceFormController;
import vn.edu.giadinh.presentation.OpenAverageInvoiceForm.OpenAverageInvoiceFormModel;
import vn.edu.giadinh.presentation.OpenAverageInvoiceForm.OpenAverageInvoiceFormView;
import vn.edu.giadinh.business.InvoiceListViewUseCase;
public class InvoiceListViewController {
	  private final InvoiceListViewUseCase useCase;

	    // Constructor nhận useCase
	    public InvoiceListViewController(InvoiceListViewUseCase useCase) {
	        this.useCase = useCase;
	    }

	  public void loadInvoiceList() {
	        useCase.loadInvoices();
	    }
    // Mở form tính trung bình
    public void openAverageInvoiceForm() {
        MockInvoiceListViewDAO mockDAO = new MockInvoiceListViewDAO();
        OpenAverageInvoiceFormGateway gateway = new OpenAverageInvoiceFormDAO(mockDAO);
        OpenAverageInvoiceFormUseCase useCase = new OpenAverageInvoiceFormUseCase(gateway);
        OpenAverageInvoiceFormModel model = new OpenAverageInvoiceFormModel();
        OpenAverageInvoiceFormController controller = new OpenAverageInvoiceFormController(model, useCase);
        new OpenAverageInvoiceFormView(controller, model);
    }
}
