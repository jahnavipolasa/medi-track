package util;

import entity.Appointment;
import entity.AppointmentStatus;
import entity.Doctor;
import entity.Patient;

import java.time.LocalDateTime;
import java.util.Map;

public class Validator {

    public static boolean doctorValidator(Doctor doctor){
        return doctor.getId() != null &&
                doctor.getFirstName() != null &&
                doctor.getLastName() != null &&
                doctor.getAge() > 0 && doctor.getAge() <= 120 &&
                doctor.getSpecialization() != null &&
                doctor.getPhoneNumber().matches("\\d{10}");
    }

    public static boolean patientValidator(Patient patient) {
        return patient.getId() != null &&
                patient.getFirstName() != null &&
                patient.getLastName() != null &&
                patient.getAge() > 0 && patient.getAge() <= 120 &&
                patient.getPhoneNumber().matches("\\d{10}");
    }

    public static boolean appointmentValidator(Doctor doctor, Patient patient, LocalDateTime appointmentDateTime,Map<Long, Appointment> appointments){
        return doctor !=null && patient !=null && doctorValidator(doctor) && patientValidator(patient) &&
                appointmentDateTime !=null && appointmentDateTime.isAfter(LocalDateTime.now()) && isTimeSlotAvailable(doctor.getId(), appointmentDateTime,appointments);
    }

    public static boolean isTimeSlotAvailable(Long doctorId, LocalDateTime appointmentDateTime, Map<Long, Appointment> appointments) {
        if (doctorId == null || appointmentDateTime == null) {
            return false;
        }

        return appointments.values().stream()
                .filter(appointment -> appointment.getDoctor() != null &&
                        doctorId.equals(appointment.getDoctor().getId()))
                .filter(appointment -> appointment.getStatus() != AppointmentStatus.CANCELLED)
                .noneMatch(appointment -> {
                    LocalDateTime existingTime = appointment.getAppointmentDateTime();
                    return appointmentDateTime.isEqual(existingTime) ||
                            (appointmentDateTime.isAfter(existingTime) &&
                                    appointmentDateTime.isBefore(existingTime.plusHours(1))) ||
                            (appointmentDateTime.isBefore(existingTime) &&
                                    appointmentDateTime.plusHours(1).isAfter(existingTime));
                });
    }
}