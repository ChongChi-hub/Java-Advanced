package presentation;

import dao.PharmacyDAO;
import model.Pharmacy;

import java.util.List;

public class PharmacyPresentation {
    public void printAllMedicine() {
        List<Pharmacy> pharmacies = PharmacyDAO.getAllMedicines();

        pharmacies.forEach(medicine -> System.out.println("Tên: " + medicine.getMedicineName() + " - Tồn kho: " + medicine.getStock()));
    }
}
