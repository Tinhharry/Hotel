package vn.edu.giadinh.presentation.OpenAverageInvoiceForm;

import javax.swing.*;

import vn.edu.giadinh.persistence.OpenAverageInvoiceForm.AverageDTO;

import java.awt.*;

public class OpenAverageInvoiceFormView extends JFrame {

    private OpenAverageInvoiceFormController controller;
    private JTextField txtMonth;
    private JTextField txtYear;
    private JButton btnCalculate;
    private JTextArea txtResult;

    public OpenAverageInvoiceFormView(OpenAverageInvoiceFormController controller, OpenAverageInvoiceFormModel model) {
        this.controller = controller;

        setTitle("Tính trung bình hóa đơn");
        setSize(400, 250);
        setLayout(new GridBagLayout());
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Tháng
        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("Nhập tháng:"), gbc);
        txtMonth = new JTextField();
        gbc.gridx = 1;
        add(txtMonth, gbc);

        // Năm
        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Nhập năm:"), gbc);
        txtYear = new JTextField();
        gbc.gridx = 1;
        add(txtYear, gbc);

        // Nút
        btnCalculate = new JButton("Tính trung bình");
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        add(btnCalculate, gbc);

        // TextArea kết quả
        txtResult = new JTextArea(5, 30);
        txtResult.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(txtResult);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(scrollPane, gbc);

        // Sự kiện
        btnCalculate.addActionListener(e -> calculateAverage());

        setVisible(true);
    }

    private void calculateAverage() {
        try {
            int month = Integer.parseInt(txtMonth.getText());
            int year = Integer.parseInt(txtYear.getText());
            AverageDTO result = controller.calculateAverage(month, year);

            txtResult.setText(String.format(
                    "Tháng: %d/%d\nTổng hóa đơn: %d\nTổng tiền: %, .0f VNĐ\nTrung bình: %, .0f VNĐ",
                    month, year, result.getTotalInvoices(), result.getTotalAmount(), result.getAverageAmount()
            ));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Nhập số hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
}
