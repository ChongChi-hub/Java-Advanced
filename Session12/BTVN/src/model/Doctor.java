package model;

public class Doctor {
    private int doctorId;
    private String fullName;
    private String specialist;

    public Doctor(int doctorId, String fullName, String specialist) {
        this.doctorId = doctorId;
        this.fullName = fullName;
        this.specialist = specialist;
    }

    public Doctor() {
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getSpecialist() {
        return specialist;
    }

    public void setSpecialist(String specialist) {
        this.specialist = specialist;
    }
}
