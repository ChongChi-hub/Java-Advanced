package service;

import dao.BedDAO;

public class BedService {
    private final BedDAO bedsDAO = new BedDAO();

    public boolean processHospitalAdmission(int bedId) {
        int rowsAffected = bedsDAO.updateBedStatus(bedId, "Occupied");

        return rowsAffected != 0;
    }
}
