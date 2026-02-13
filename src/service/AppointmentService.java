package service;

import entity.Appointment;
import entity.AppointmentStatus;
import entity.Doctor;
import entity.Patient;
import exception.AppointmentFoundNotException;
import exception.InvalidDataException;
import util.IdGenerator;
import util.Validator;
import java.util.*;
import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class AppointmentService {
    private final Map<Long, Appointment> appointments;

    public AppointmentService() {
        this.appointments = new ConcurrentHashMap<>();
    }

    public Appointment createAppointment(Doctor doctor, Patient patient, LocalDateTime appointmentDateTime) throws InvalidDataException {
        if(Validator.appointmentValidator(doctor,patient,appointmentDateTime,appointments)) {
            Long appointmentId = IdGenerator.generateId();
            Appointment appointment = new Appointment(
                    appointmentId,
                    doctor,
                    patient,
                    appointmentDateTime,
                    AppointmentStatus.SCHEDULED
            );

            appointments.put(appointmentId, appointment);

            return appointment;
        }
        throw new InvalidDataException("invalid data creating appointment");
    }

    public Optional<Appointment> viewAppointment(Long appointmentId) {
        if (appointmentId == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(appointments.get(appointmentId));
    }

    public List<Appointment> viewAppointmentsByDoctor(Long doctorId) {
        if (doctorId == null) {
            return new ArrayList<>();
        }

        return appointments.values().stream()
                .filter(appointment -> appointment.getDoctor() != null &&
                        doctorId.equals(appointment.getDoctor().getId()))
                .sorted(Comparator.comparing(Appointment::getAppointmentDateTime))
                .collect(Collectors.toList());
    }

    public List<Appointment> viewAppointmentsByPatient(Long patientId) {
        if (patientId == null) {
            return new ArrayList<>();
        }

        return appointments.values().stream()
                .filter(appointment -> appointment.getPatient() != null &&
                        patientId.equals(appointment.getPatient().getId()))
                .sorted(Comparator.comparing(Appointment::getAppointmentDateTime))
                .collect(Collectors.toList());
    }

    public List<Appointment> viewAllAppointments() {
        return new ArrayList<>(appointments.values());
    }

    public boolean cancelAppointment(Long appointmentId) throws AppointmentFoundNotException {
        if (appointmentId == null) {
            return false;
        }

        Appointment appointment = appointments.get(appointmentId);

        if (appointment == null) {
            return false;
        }

        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new AppointmentFoundNotException("Appointment is already cancelled");
        }
        if (appointment.getStatus() == AppointmentStatus.COMPLETED) {
            throw new AppointmentFoundNotException("Cannot cancel a completed appointment");
        }

        appointment.setStatus(AppointmentStatus.CANCELLED);

        return true;
    }
}
