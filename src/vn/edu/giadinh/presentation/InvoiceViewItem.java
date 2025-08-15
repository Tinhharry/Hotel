package vn.edu.giadinh.presentation;

public class InvoiceViewItem {
    public String id;
    public String date;
    public String name;
    public String room;
    public String type;
    public double total;

    public InvoiceViewItem(String id, String date, String name, String room, String type, double total) {
        this.id = id;
        this.date = date;
        this.name = name;
        this.room = room;
        this.type = type;
        this.total = total;
    }

    public InvoiceViewItem() {
        // constructor mặc định
    }

    // Nếu cần, thêm getter/setter
}
