package bd.edu.seu.restaurant.model;

public class BookTableModel
{
    private String customerNumber;
    private String quality;
    private String date;
    private int quantity;

    private double price;

    private String name;

    private double totalPrice;


    public BookTableModel() {
    }

    public BookTableModel(String customerNumber, String quality, String date, int quantity, double price, String name) {
        this.customerNumber = customerNumber;
        this.quality = quality;
        this.date = date;
        this.quantity = quantity;
        this.price = price;
        this.name = name;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    public String getQuality() {
        return quality;
    }

    public void setQuality(String quality) {
        this.quality = quality;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public double getTotalPrice() {
        return quantity * price;
    }
}
