package vn.edu.giadinh.business;

import java.util.List;

import vn.edu.giadinh.presentation.InvoiceViewItem;

public class InvoiceViewDTO<items> {
    private String id;
    private String name;
    private String date;
    private String room;
    private String type;
    private double total;
    private List<InvoiceViewItem> items;

    // Getters và Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }

    public List<InvoiceViewItem> getItems() { return items; }
    public void setItems(List<InvoiceViewItem> items) { this.items = items; }
}
