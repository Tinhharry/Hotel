package vn.edu.giadinh.presentation;
import vn.edu.giadinh.business.Invoice;
import vn.edu.giadinh.presentation.InvoiceViewModel;
import vn.edu.giadinh.presentation.InvoiceViewItem;
import vn.edu.giadinh.business.OpenAverageInvoiceForm.*;
import vn.edu.giadinh.persistence.OpenAverageInvoiceForm.*;
import vn.edu.giadinh.presentation.OpenAverageInvoiceForm.*;
import vn.edu.giadinh.persistence.MockInvoiceListViewDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;


public class InvoiceListViewUI extends JFrame implements Subscriber {
    private JTable table;
    private InvoiceViewModel viewModel;
    private InvoiceListViewController controller;

    public InvoiceListViewUI(InvoiceViewModel viewModel, InvoiceListViewController controller) {
        this.viewModel = viewModel;
        this.controller = controller;
        viewModel.addSubscriber(this);

        setTitle("Danh sách hóa đơn");
        setSize(800, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Bảng hiển thị hóa đơn ở giữa
        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Panel chứa nút ở phía trên
        JPanel topPanel = new JPanel(new BorderLayout());
        JPanel rightButtonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        JButton btnAverage = new JButton("Tính trung bình theo tháng");
        btnAverage.setPreferredSize(new Dimension(200, 24));
        btnAverage.addActionListener(e -> openAverageWindow());
        rightButtonPanel.add(btnAverage);

        topPanel.add(rightButtonPanel, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);  // đưa topPanel lên đầu cửa sổ
    }

    private void openAverageWindow() {
        // 1. DAO gốc
        MockInvoiceListViewDAO mockDAO = new MockInvoiceListViewDAO();

        // 2. DAO cho tính trung bình
        OpenAverageInvoiceFormGateway gateway = new OpenAverageInvoiceFormDAO(mockDAO);

        // 3. UseCase
        OpenAverageInvoiceFormUseCase useCase = new OpenAverageInvoiceFormUseCase(gateway);

        // 4. Model
        OpenAverageInvoiceFormModel model = new OpenAverageInvoiceFormModel();

        // 5. Controller
        OpenAverageInvoiceFormController controller = new OpenAverageInvoiceFormController(model, useCase);

        // 6. Mở View
        new OpenAverageInvoiceFormView(controller, model);
    }

   
    @Override
    public void update() {
        List<InvoiceViewItem> data = viewModel.getInvoices();
        String[] headers = {"Mã HD", "Ngày", "Tên KH", "Mã phòng", "Loại", "Thành tiền"};
        DefaultTableModel model = new DefaultTableModel(headers, 0);

        
        java.text.DecimalFormat df = new java.text.DecimalFormat("#,### VNĐ");


        for (InvoiceViewItem item : data) {
            String formattedTotal = df.format(item.total); // đổi từ 10000000 -> 10,000,000
            model.addRow(new Object[]{
                item.id,
                item.date,
                item.name,
                item.room,
                item.type,
                formattedTotal
            });
        }

        table.setModel(model);
    }

}
