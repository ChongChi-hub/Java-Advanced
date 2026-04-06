package model;

public class Pharmacy {
    private int id;
    private String medicineName;
    private int stock;

    public Pharmacy(int id, String medicineName, int stock) {
        this.id = id;
        this.medicineName = medicineName;
        this.stock = stock;
    }

    public Pharmacy() {
    }

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
