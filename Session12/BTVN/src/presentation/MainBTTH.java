package presentation;

import dao.AppointmentDAO;
import model.Appointment;

import java.sql.Date;
import java.util.List;

public class MainBTTH {
    public static void main(String[] args) {
        AppointmentDAO repository = new AppointmentDAO();

        Appointment newAppt = new Appointment(0, "Tran Van B", Date.valueOf("2026-04-15"), "Dr. Nguyen", "Scheduled");
        repository.addAppointment(newAppt);

        List<Appointment> list = repository.getAllAppointments();
        for (Appointment appt : list) {
            System.out.println(appt);
        }

        if (!list.isEmpty()) {
            Appointment firstAppt = list.get(0);
            firstAppt.setStatus("Completed");
            repository.updateAppointment(firstAppt);

            Appointment updatedAppt = repository.getAppointmentById(firstAppt.getId());
            System.out.println(updatedAppt);

            repository.deleteAppointment(firstAppt.getId());
        }
    }
}