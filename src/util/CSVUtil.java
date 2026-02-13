package util;

import entity.*;
import exception.InvalidDataException;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CSVUtil {
    private static final String DELIMITER = ",";
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void writeDoctorsToCSV(List<Doctor> doctors, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {

            writer.write("id,firstName,lastName,age,gender,phoneNumber,address,specialization,consultationFee,yearsOfExperience");
            writer.newLine();

            for (Doctor doctor : doctors) {
                String line = String.join(DELIMITER,
                        String.valueOf(doctor.getId()),
                        escapeCsv(doctor.getFirstName()),
                        escapeCsv(doctor.getLastName()),
                        String.valueOf(doctor.getAge()),
                        doctor.getGender().toString(),
                        doctor.getPhoneNumber(),
                        escapeCsv(doctor.getAddress()),
                        doctor.getSpecialization().toString(),
                        String.valueOf(doctor.getConsultationFee()),
                        String.valueOf(doctor.getYearsOfExperience())
                );
                writer.write(line);
                writer.newLine();
            }
        }
    }

    public static List<Doctor> readDoctorsFromCSV(String filename) throws IOException, InvalidDataException {
        List<Doctor> doctors = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(DELIMITER);

                if (parts.length < 10) {
                    throw new InvalidDataException("Invalid doctor CSV format");
                }

                Doctor doctor = new Doctor(
                        unescapeCsv(parts[1]),
                        unescapeCsv(parts[2]),
                        Integer.parseInt(parts[3]),
                        Gender.valueOf(parts[4]),
                        parts[5],
                        unescapeCsv(parts[6]),
                        Type.DOCTOR,
                        Specialization.valueOf(parts[7]),
                        Double.parseDouble(parts[8]),
                        Integer.parseInt(parts[9])
                );

                doctor.setId(Long.parseLong(parts[0]));
                doctors.add(doctor);
            }
        }

        return doctors;
    }

    public static void writePatientsToCSV(List<Patient> patients, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("id,firstName,lastName,age,gender,phoneNumber,address,bloodGroup,medicalHistory,allergies");
            writer.newLine();

            for (Patient patient : patients) {
                String line = String.join(DELIMITER,
                        String.valueOf(patient.getId()),
                        escapeCsv(patient.getFirstName()),
                        escapeCsv(patient.getLastName()),
                        String.valueOf(patient.getAge()),
                        patient.getGender().toString(),
                        patient.getPhoneNumber(),
                        escapeCsv(patient.getAddress()),
                        escapeCsv(patient.getBloodGroup()),
                        escapeCsv(patient.getMedicalHistory()),
                        escapeCsv(patient.getAllergies())
                );
                writer.write(line);
                writer.newLine();
            }
        }
    }

    public static List<Patient> readPatientsFromCSV(String filename) throws IOException, InvalidDataException {
        List<Patient> patients = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(DELIMITER);

                if (parts.length < 10) {
                    throw new InvalidDataException("Invalid patient CSV format");
                }

                Patient patient = new Patient(
                        unescapeCsv(parts[1]),
                        unescapeCsv(parts[2]),
                        Integer.parseInt(parts[3]),
                        Gender.valueOf(parts[4]),
                        parts[5],
                        unescapeCsv(parts[6]),
                        Type.PATIENT,
                        unescapeCsv(parts[7]),
                        unescapeCsv(parts[8]),
                        unescapeCsv(parts[9])
                );

                patient.setId(Long.parseLong(parts[0]));
                patients.add(patient);
            }
        }

        return patients;
    }

    public static void writeAppointmentsToCSV(List<Appointment> appointments, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("id,doctorId,patientId,appointmentDateTime,status");
            writer.newLine();

            for (Appointment appointment : appointments) {
                String line = String.join(DELIMITER,
                        String.valueOf(appointment.getId()),
                        String.valueOf(appointment.getDoctor().getId()),
                        String.valueOf(appointment.getPatient().getId()),
                        appointment.getAppointmentDateTime().format(DATE_FORMATTER),
                        appointment.getStatus().toString()
                );
                writer.write(line);
                writer.newLine();
            }
        }
    }

    public static List<Appointment> readAppointmentsFromCSV(
            String filename,
            List<Doctor> doctors,
            List<Patient> patients) throws IOException, InvalidDataException {

        List<Appointment> appointments = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line = reader.readLine();

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(DELIMITER);

                if (parts.length < 5) {
                    throw new InvalidDataException("Invalid appointment CSV format");
                }

                Long doctorId = Long.parseLong(parts[1]);
                Long patientId = Long.parseLong(parts[2]);

                Doctor doctor = doctors.stream()
                        .filter(d -> d.getId().equals(doctorId))
                        .findFirst()
                        .orElseThrow(() -> new InvalidDataException("Doctor not found with ID: " + doctorId));

                Patient patient = patients.stream()
                        .filter(p -> p.getId().equals(patientId))
                        .findFirst()
                        .orElseThrow(() -> new InvalidDataException("Patient not found with ID: " + patientId));

                Appointment appointment = new Appointment(
                        Long.parseLong(parts[0]),
                        doctor,
                        patient,
                        LocalDateTime.parse(parts[3], DATE_FORMATTER),
                        AppointmentStatus.valueOf(parts[4])
                );

                appointments.add(appointment);
            }
        }

        return appointments;
    }


    private static String escapeCsv(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    private static String unescapeCsv(String value) {
        if (value == null) {
            return "";
        }
        if (value.startsWith("\"") && value.endsWith("\"")) {
            return value.substring(1, value.length() - 1).replace("\"\"", "\"");
        }
        return value;
    }
}