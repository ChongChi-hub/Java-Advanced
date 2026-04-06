package model;

public class Patient {
    private int patientId;
    private String fullName;
    private int age;
    private String diagnosis;

    public Patient(int patientId, String fullName, int age, String diagnosis) {
        this.patientId = patientId;
        this.fullName = fullName;
        this.age = age;
        this.diagnosis = diagnosis;
    }

    public Patient() {
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
}
