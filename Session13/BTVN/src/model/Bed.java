package model;

public class Bed {
    private int bedId;
    private String bedStatus;

    public Bed(int bedId, String bedStatus) {
        this.bedId = bedId;
        this.bedStatus = bedStatus;
    }

    public Bed() {
    }

    public int getBedId() {
        return bedId;
    }

    public void setBedId(int bedId) {
        this.bedId = bedId;
    }

    public String getBedStatus() {
        return bedStatus;
    }

    public void setBedStatus(String bedStatus) {
        this.bedStatus = bedStatus;
    }
}
