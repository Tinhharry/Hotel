package vn.edu.giadinh;

import vn.edu.giadinh.business.*;
import vn.edu.giadinh.presentation.InvoiceListViewUI;
import vn.edu.giadinh.presentation.InvoiceViewModel;
import vn.edu.giadinh.persistence.MockInvoiceListViewDAO;
import vn.edu.giadinh.persistence.InvoiceGateway;
import vn.edu.giadinh.presentation.InvoiceListViewController;

public class AppInvoice {
    public static void main(String[] args) throws Exception {
        InvoiceViewModel model = new InvoiceViewModel();

        // 👉 Dùng DAO thật (MySQL)
        InvoiceGateway gateway = new MockInvoiceListViewDAO();

        // 👉 Hoặc dùng DAO giả (Mock)
        // InvoiceGateway gateway = new MockInvoiceListViewDAO();

        InvoiceListViewUseCase useCase = new InvoiceListViewUseCase(gateway, model);
        InvoiceListViewController controller = new InvoiceListViewController(useCase);
        InvoiceListViewUI ui = new InvoiceListViewUI(model, controller);

        ui.setVisible(true);
        controller.loadInvoiceList();
    }
}
