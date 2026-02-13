import entity.*;
import exception.AppointmentFoundNotException;
import exception.InvalidDataException;
import service.AppointmentService;
import service.BillGenerationService;
import service.BillSummaryGenerationService;
import util.*;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final DataStore<Doctor> doctorStore = new DataStore<>();
    private static final DataStore<Patient> patientStore = new DataStore<>();
    private static final AppointmentService appointmentService = new AppointmentService();
    private static final BillGenerationService billService = new BillGenerationService();
    private static final BillSummaryGenerationService billSummaryService = new BillSummaryGenerationService();

    private static final String DOCTORS_CSV = "doctors.csv";
    private static final String PATIENTS_CSV = "patients.csv";
    private static final String APPOINTMENTS_CSV = "appointments.csv";
    private static final String SYSTEM_DATA_SER = "system_data.ser";

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║     HOSPITAL MANAGEMENT SYSTEM - WELCOME               ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        if (args.length > 0 && "--loadData".equals(args[0])) {
            loadPersistedData();
        }

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    doctorManagementMenu();
                    break;
                case 2:
                    patientManagementMenu();
                    break;
                case 3:
                    appointmentManagementMenu();
                    break;
                case 4:
                    billingMenu();
                    break;
                case 5:
                    dataManagementMenu();
                    break;
                case 6:
                    searchMenu();
                    break;
                case 7:
                    saveAllData();
                    System.out.println("✓ All data saved successfully!");
                    break;
                case 8:
                    System.out.println("\n╔════════════════════════════════════════════════════════╗");
                    System.out.println("║  Thank you for using Hospital Management System!      ║");
                    System.out.println("╚════════════════════════════════════════════════════════╝");
                    running = false;
                    break;
                default:
                    System.out.println("✗ Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n════════════════════════════════════════════════════════");
        System.out.println("                    MAIN MENU");
        System.out.println("════════════════════════════════════════════════════════");
        System.out.println("1.  Doctor Management");
        System.out.println("2.  Patient Management");
        System.out.println("3.  Appointment Management");
        System.out.println("4.  Billing");
        System.out.println("5.  Data Management (Import/Export)");
        System.out.println("6.  Search Operations");
        System.out.println("7.  Save All Data");
        System.out.println("8.  Exit");
        System.out.println("════════════════════════════════════════════════════════");
    }

    private static void doctorManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n──────────────── DOCTOR MANAGEMENT ────────────────");
            System.out.println("1. Add New Doctor");
            System.out.println("2. View All Doctors");
            System.out.println("3. Update Doctor");
            System.out.println("4. Delete Doctor");
            System.out.println("5. Search Doctor by ID");
            System.out.println("6. Back to Main Menu");
            System.out.println("───────────────────────────────────────────────────");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addDoctor();
                    break;
                case 2:
                    viewAllDoctors();
                    break;
                case 3:
                    updateDoctor();
                    break;
                case 4:
                    deleteDoctor();
                    break;
                case 5:
                    searchDoctorById();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("✗ Invalid choice.");
            }
        }
    }

    private static void addDoctor() {
        System.out.println("\n>>> Add New Doctor <<<");
        try {
            scanner.nextLine(); // consume newline
            System.out.print("First Name: ");
            String firstName = scanner.nextLine();
            System.out.print("Last Name: ");
            String lastName = scanner.nextLine();
            int age = getIntInput("Age: ");

            System.out.println("Gender (MALE/FEMALE/OTHER): ");
            Gender gender = Gender.valueOf(scanner.next().toUpperCase());

            scanner.nextLine(); // consume newline
            System.out.print("Phone Number (10 digits): ");
            String phoneNumber = scanner.nextLine();
            System.out.print("Address: ");
            String address = scanner.nextLine();

            System.out.println("Specialization:");
            displaySpecializations();
            Specialization specialization = Specialization.valueOf(scanner.next().toUpperCase());

            double consultationFee = getDoubleInput("Consultation Fee: ");
            int yearsOfExperience = getIntInput("Years of Experience: ");

            Doctor doctor = new Doctor(firstName, lastName, age, gender, phoneNumber,
                    address, Type.DOCTOR, specialization, consultationFee,
                    yearsOfExperience);

            doctorStore.create(doctor, Type.DOCTOR);
            System.out.println("✓ Doctor added successfully! ID: " + doctor.getId());

        } catch (Exception e) {
            System.out.println("✗ Error adding doctor: " + e.getMessage());
        }
    }

    private static void viewAllDoctors() {
        System.out.println("\n>>> All Doctors <<<");
        List<Doctor> doctors = doctorStore.searchPerson(Type.DOCTOR);
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
        } else {
            System.out.println("─".repeat(150));
            System.out.printf("%-5s %-15s %-15s %-5s %-10s %-15s %-20s %-10s %-10s%n",
                    "ID", "First Name", "Last Name", "Age", "Gender", "Specialization",
                    "Phone", "Fee", "Experience");
            System.out.println("─".repeat(150));
            for (Doctor doctor : doctors) {
                System.out.printf("%-5d %-15s %-15s %-5d %-10s %-15s %-20s %-10.2f %-10d%n",
                        doctor.getId(), doctor.getFirstName(), doctor.getLastName(),
                        doctor.getAge(), doctor.getGender(), doctor.getSpecialization(),
                        doctor.getPhoneNumber(), doctor.getConsultationFee(),
                        doctor.getYearsOfExperience());
            }
            System.out.println("─".repeat(150));
        }
    }

    private static void updateDoctor() {
        System.out.println("\n>>> Update Doctor <<<");
        Long id = getLongInput("Enter Doctor ID to update: ");

        try {
            Doctor doctor = doctorStore.getByID(id);
            System.out.println("Current Details: " + doctor);

            scanner.nextLine();
            System.out.print("New First Name (or press Enter to keep current): ");
            String firstName = scanner.nextLine();
            if (!firstName.isEmpty()) doctor.setFirstName(firstName);

            System.out.print("New Last Name (or press Enter to keep current): ");
            String lastName = scanner.nextLine();
            if (!lastName.isEmpty()) doctor.setLastName(lastName);

            System.out.print("New Age (or 0 to keep current): ");
            int age = getIntInput("");
            if (age > 0) doctor.setAge(age);

            double fee = getDoubleInput("New Consultation Fee (or 0 to keep current): ");
            if (fee > 0) doctor.setConsultationFee(fee);

            doctorStore.update(id, doctor);
            System.out.println("✓ Doctor updated successfully!");

        } catch (Exception e) {
            System.out.println("✗ Error updating doctor: " + e.getMessage());
        }
    }

    private static void deleteDoctor() {
        System.out.println("\n>>> Delete Doctor <<<");
        Long id = getLongInput("Enter Doctor ID to delete: ");

        try {
            doctorStore.delete(id);
            System.out.println("✓ Doctor deleted successfully!");
        } catch (Exception e) {
            System.out.println("✗ Error deleting doctor: " + e.getMessage());
        }
    }

    private static void searchDoctorById() {
        System.out.println("\n>>> Search Doctor by ID <<<");
        Long id = getLongInput("Enter Doctor ID: ");

        try {
            Doctor doctor = doctorStore.getByID(id);
            System.out.println("\n" + doctor);
        } catch (Exception e) {
            System.out.println("✗ Doctor not found: " + e.getMessage());
        }
    }

    private static void patientManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n──────────────── PATIENT MANAGEMENT ────────────────");
            System.out.println("1. Add New Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Search Patient by ID");
            System.out.println("6. Back to Main Menu");
            System.out.println("────────────────────────────────────────────────────");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    viewAllPatients();
                    break;
                case 3:
                    updatePatient();
                    break;
                case 4:
                    deletePatient();
                    break;
                case 5:
                    searchPatientById();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("✗ Invalid choice.");
            }
        }
    }

    private static void addPatient() {
        System.out.println("\n>>> Add New Patient <<<");
        try {
            scanner.nextLine();
            System.out.print("First Name: ");
            String firstName = scanner.nextLine();
            System.out.print("Last Name: ");
            String lastName = scanner.nextLine();
            int age = getIntInput("Age: ");

            System.out.println("Gender (MALE/FEMALE/OTHER): ");
            Gender gender = Gender.valueOf(scanner.next().toUpperCase());

            scanner.nextLine();
            System.out.print("Phone Number (10 digits): ");
            String phoneNumber = scanner.nextLine();
            System.out.print("Address: ");
            String address = scanner.nextLine();
            System.out.print("Blood Group: ");
            String bloodGroup = scanner.nextLine();
            System.out.print("Medical History: ");
            String medicalHistory = scanner.nextLine();
            System.out.print("Allergies: ");
            String allergies = scanner.nextLine();

            Patient patient = new Patient(firstName, lastName, age, gender, phoneNumber,
                    address, Type.PATIENT, bloodGroup, medicalHistory,
                    allergies);

            patientStore.create(patient, Type.PATIENT);
            System.out.println("✓ Patient added successfully! ID: " + patient.getId());

        } catch (Exception e) {
            System.out.println("✗ Error adding patient: " + e.getMessage());
        }
    }

    private static void viewAllPatients() {
        System.out.println("\n>>> All Patients <<<");
        List<Patient> patients = patientStore.searchPerson(Type.PATIENT);
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
        } else {
            System.out.println("─".repeat(150));
            System.out.printf("%-5s %-15s %-15s %-5s %-10s %-15s %-12s %-30s%n",
                    "ID", "First Name", "Last Name", "Age", "Gender", "Phone",
                    "Blood Group", "Medical History");
            System.out.println("─".repeat(150));
            for (Patient patient : patients) {
                System.out.printf("%-5d %-15s %-15s %-5d %-10s %-15s %-12s %-30s%n",
                        patient.getId(), patient.getFirstName(), patient.getLastName(),
                        patient.getAge(), patient.getGender(), patient.getPhoneNumber(),
                        patient.getBloodGroup(), patient.getMedicalHistory());
            }
            System.out.println("─".repeat(150));
        }
    }

    private static void updatePatient() {
        System.out.println("\n>>> Update Patient <<<");
        Long id = getLongInput("Enter Patient ID to update: ");

        try {
            Patient patient = patientStore.getByID(id);
            System.out.println("Current Details: " + patient);

            scanner.nextLine();
            System.out.print("New First Name (or press Enter to keep current): ");
            String firstName = scanner.nextLine();
            if (!firstName.isEmpty()) patient.setFirstName(firstName);

            System.out.print("New Last Name (or press Enter to keep current): ");
            String lastName = scanner.nextLine();
            if (!lastName.isEmpty()) patient.setLastName(lastName);

            System.out.print("New Medical History (or press Enter to keep current): ");
            String medicalHistory = scanner.nextLine();
            if (!medicalHistory.isEmpty()) patient.setMedicalHistory(medicalHistory);

            patientStore.update(id, patient);
            System.out.println("✓ Patient updated successfully!");

        } catch (Exception e) {
            System.out.println("✗ Error updating patient: " + e.getMessage());
        }
    }

    private static void deletePatient() {
        System.out.println("\n>>> Delete Patient <<<");
        Long id = getLongInput("Enter Patient ID to delete: ");

        try {
            patientStore.delete(id);
            System.out.println("✓ Patient deleted successfully!");
        } catch (Exception e) {
            System.out.println("✗ Error deleting patient: " + e.getMessage());
        }
    }

    private static void searchPatientById() {
        System.out.println("\n>>> Search Patient by ID <<<");
        Long id = getLongInput("Enter Patient ID: ");

        try {
            Patient patient = patientStore.getByID(id);
            System.out.println("\n" + patient);
        } catch (Exception e) {
            System.out.println("✗ Patient not found: " + e.getMessage());
        }
    }

    private static void appointmentManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n──────────────── APPOINTMENT MANAGEMENT ────────────────");
            System.out.println("1. Schedule New Appointment");
            System.out.println("2. View Appointment by ID");
            System.out.println("3. View All Appointments");
            System.out.println("4. View Appointments by Doctor");
            System.out.println("5. View Appointments by Patient");
            System.out.println("6. Cancel Appointment");
            System.out.println("7. Back to Main Menu");
            System.out.println("────────────────────────────────────────────────────────");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    scheduleAppointment();
                    break;
                case 2:
                    viewAppointmentById();
                    break;
                case 3:
                    viewAllAppointments();
                    break;
                case 4:
                    viewAppointmentsByDoctor();
                    break;
                case 5:
                    viewAppointmentsByPatient();
                    break;
                case 6:
                    cancelAppointment();
                    break;
                case 7:
                    back = true;
                    break;
                default:
                    System.out.println("✗ Invalid choice.");
            }
        }
    }

    private static void scheduleAppointment() {
        System.out.println("\n>>> Schedule New Appointment <<<");
        try {
            Long doctorId = getLongInput("Enter Doctor ID: ");
            Doctor doctor = doctorStore.getByID(doctorId);

            Long patientId = getLongInput("Enter Patient ID: ");
            Patient patient = patientStore.getByID(patientId);

            scanner.nextLine(); // consume newline
            System.out.print("Enter Appointment Date & Time (yyyy-MM-dd HH:mm): ");
            String dateTimeStr = scanner.nextLine();
            LocalDateTime appointmentDateTime = LocalDateTime.parse(dateTimeStr, DATE_TIME_FORMATTER);

            Appointment appointment = appointmentService.createAppointment(doctor, patient, appointmentDateTime);
            System.out.println("✓ Appointment scheduled successfully!");
            System.out.println("   Appointment ID: " + appointment.getId());
            System.out.println("   Doctor: Dr. " + doctor.getFirstName() + " " + doctor.getLastName());
            System.out.println("   Patient: " + patient.getFirstName() + " " + patient.getLastName());
            System.out.println("   Date & Time: " + appointmentDateTime.format(DATE_TIME_FORMATTER));

        } catch (InvalidDataException e) {
            System.out.println("✗ Error scheduling appointment: " + e.getMessage());
        } catch (DateTimeParseException e) {
            System.out.println("✗ Invalid date format. Please use yyyy-MM-dd HH:mm");
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }

    private static void viewAppointmentById() {
        System.out.println("\n>>> View Appointment <<<");
        Long id = getLongInput("Enter Appointment ID: ");

        Optional<Appointment> appointment = appointmentService.viewAppointment(id);
        if (appointment.isPresent()) {
            displayAppointment(appointment.get());
        } else {
            System.out.println("✗ Appointment not found!");
        }
    }

    private static void viewAllAppointments() {
        System.out.println("\n>>> All Appointments <<<");
        List<Appointment> appointments = appointmentService.viewAllAppointments();

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            displayAppointmentTable(appointments);
        }
    }

    private static void viewAppointmentsByDoctor() {
        System.out.println("\n>>> Appointments by Doctor <<<");
        Long doctorId = getLongInput("Enter Doctor ID: ");

        List<Appointment> appointments = appointmentService.viewAppointmentsByDoctor(doctorId);
        if (appointments.isEmpty()) {
            System.out.println("No appointments found for this doctor.");
        } else {
            displayAppointmentTable(appointments);
        }
    }

    private static void viewAppointmentsByPatient() {
        System.out.println("\n>>> Appointments by Patient <<<");
        Long patientId = getLongInput("Enter Patient ID: ");

        List<Appointment> appointments = appointmentService.viewAppointmentsByPatient(patientId);
        if (appointments.isEmpty()) {
            System.out.println("No appointments found for this patient.");
        } else {
            displayAppointmentTable(appointments);
        }
    }

    private static void cancelAppointment() {
        System.out.println("\n>>> Cancel Appointment <<<");
        Long id = getLongInput("Enter Appointment ID to cancel: ");

        try {
            boolean cancelled = appointmentService.cancelAppointment(id);
            if (cancelled) {
                System.out.println("✓ Appointment cancelled successfully!");
            } else {
                System.out.println("✗ Failed to cancel appointment.");
            }
        } catch (AppointmentFoundNotException e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }

    private static void billingMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n──────────────── BILLING ────────────────");
            System.out.println("1. Generate Bill for Appointment");
            System.out.println("2. View Bill Summary");
            System.out.println("3. Back to Main Menu");
            System.out.println("─────────────────────────────────────────");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    generateBill();
                    break;
                case 2:
                    viewBillSummary();
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("✗ Invalid choice.");
            }
        }
    }

    private static void generateBill() {
        System.out.println("\n>>> Generate Bill <<<");
        try {
            Long appointmentId = getLongInput("Enter Appointment ID: ");
            Optional<Appointment> appointmentOpt = appointmentService.viewAppointment(appointmentId);

            if (appointmentOpt.isPresent()) {
                Appointment appointment = appointmentOpt.get();
                double baseAmount = appointment.getDoctor().getConsultationFee();

                Long billId = IdGenerator.generateId();
                Bill bill = billService.generateBill(billId, appointment, baseAmount);

                System.out.println("\n✓ Bill Generated Successfully!");
                System.out.println("─".repeat(60));
                System.out.println("Bill ID: " + bill.getId());
                System.out.println("Appointment ID: " + appointment.getId());
                System.out.println("Patient: " + appointment.getPatient().getFirstName() +
                        " " + appointment.getPatient().getLastName());
                System.out.println("Doctor: Dr. " + appointment.getDoctor().getFirstName() +
                        " " + appointment.getDoctor().getLastName());
                System.out.println("─".repeat(60));
                System.out.printf("Base Amount:        $%.2f%n", bill.getBaseAmount());
                System.out.printf("Tax:                $%.2f%n", bill.getTax());
                System.out.printf("Platform Charges:   $%.2f%n", constants.Constants.PLATFORM_CHARGES);
                System.out.println("─".repeat(60));
                System.out.printf("Total Amount:       $%.2f%n", bill.getTotalAmount());
                System.out.println("─".repeat(60));

            } else {
                System.out.println("✗ Appointment not found!");
            }
        } catch (Exception e) {
            System.out.println("✗ Error generating bill: " + e.getMessage());
        }
    }

    private static void viewBillSummary() {
        System.out.println("\n>>> View Bill Summary <<<");
        try {
            Long appointmentId = getLongInput("Enter Appointment ID: ");
            Optional<Appointment> appointmentOpt = appointmentService.viewAppointment(appointmentId);

            if (appointmentOpt.isPresent()) {
                Appointment appointment = appointmentOpt.get();
                double baseAmount = appointment.getDoctor().getConsultationFee();

                Long billId = IdGenerator.generateId();
                Bill bill = billService.generateBill(billId, appointment, baseAmount);
                BillSummary summary = billSummaryService.generateSummary(bill);

                System.out.println("\n" + summary);
            } else {
                System.out.println("✗ Appointment not found!");
            }
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }

    private static void dataManagementMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n──────────────── DATA MANAGEMENT ────────────────");
            System.out.println("1. Export Doctors to CSV");
            System.out.println("2. Export Patients to CSV");
            System.out.println("3. Export Appointments to CSV");
            System.out.println("4. Import Doctors from CSV");
            System.out.println("5. Import Patients from CSV");
            System.out.println("6. Import Appointments from CSV");
            System.out.println("7. Save All Data (Serialization)");
            System.out.println("8. Load All Data (Deserialization)");
            System.out.println("9. Back to Main Menu");
            System.out.println("──────────────────────────────────────────────────");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    exportDoctorsToCSV();
                    break;
                case 2:
                    exportPatientsToCSV();
                    break;
                case 3:
                    exportAppointmentsToCSV();
                    break;
                case 4:
                    importDoctorsFromCSV();
                    break;
                case 5:
                    importPatientsFromCSV();
                    break;
                case 6:
                    importAppointmentsFromCSV();
                    break;
                case 7:
                    saveDataViaSerialization();
                    break;
                case 8:
                    loadDataViaSerialization();
                    break;
                case 9:
                    back = true;
                    break;
                default:
                    System.out.println("✗ Invalid choice.");
            }
        }
    }

    private static void exportDoctorsToCSV() {
        try {
            List<Doctor> doctors = doctorStore.searchPerson(Type.DOCTOR);
            CSVUtil.writeDoctorsToCSV(doctors, DOCTORS_CSV);
            System.out.println("✓ Doctors exported to " + DOCTORS_CSV);
        } catch (IOException e) {
            System.out.println("✗ Error exporting doctors: " + e.getMessage());
        }
    }

    private static void exportPatientsToCSV() {
        try {
            List<Patient> patients = patientStore.searchPerson(Type.PATIENT);
            CSVUtil.writePatientsToCSV(patients, PATIENTS_CSV);
            System.out.println("✓ Patients exported to " + PATIENTS_CSV);
        } catch (IOException e) {
            System.out.println("✗ Error exporting patients: " + e.getMessage());
        }
    }

    private static void exportAppointmentsToCSV() {
        try {
            List<Appointment> appointments = appointmentService.viewAllAppointments();
            CSVUtil.writeAppointmentsToCSV(appointments, APPOINTMENTS_CSV);
            System.out.println("✓ Appointments exported to " + APPOINTMENTS_CSV);
        } catch (IOException e) {
            System.out.println("✗ Error exporting appointments: " + e.getMessage());
        }
    }

    private static void importDoctorsFromCSV() {
        try {
            File file = new File(DOCTORS_CSV);
            if (!file.exists()) {
                System.out.println("✗ File not found: " + DOCTORS_CSV);
                return;
            }

            List<Doctor> doctors = CSVUtil.readDoctorsFromCSV(DOCTORS_CSV);
            for (Doctor doctor : doctors) {
                doctorStore.create(doctor, Type.DOCTOR);
            }
            System.out.println("✓ Imported " + doctors.size() + " doctors from " + DOCTORS_CSV);
        } catch (Exception e) {
            System.out.println("✗ Error importing doctors: " + e.getMessage());
        }
    }

    private static void importPatientsFromCSV() {
        try {
            File file = new File(PATIENTS_CSV);
            if (!file.exists()) {
                System.out.println("✗ File not found: " + PATIENTS_CSV);
                return;
            }

            List<Patient> patients = CSVUtil.readPatientsFromCSV(PATIENTS_CSV);
            for (Patient patient : patients) {
                patientStore.create(patient, Type.PATIENT);
            }
            System.out.println("✓ Imported " + patients.size() + " patients from " + PATIENTS_CSV);
        } catch (Exception e) {
            System.out.println("✗ Error importing patients: " + e.getMessage());
        }
    }

    private static void importAppointmentsFromCSV() {
        try {
            File file = new File(APPOINTMENTS_CSV);
            if (!file.exists()) {
                System.out.println("✗ File not found: " + APPOINTMENTS_CSV);
                return;
            }

            List<Doctor> doctors = doctorStore.searchPerson(Type.DOCTOR);
            List<Patient> patients = patientStore.searchPerson(Type.PATIENT);

            List<Appointment> appointments = CSVUtil.readAppointmentsFromCSV(
                    APPOINTMENTS_CSV, doctors, patients);

            System.out.println("✓ Imported " + appointments.size() + " appointments from " + APPOINTMENTS_CSV);
        } catch (Exception e) {
            System.out.println("✗ Error importing appointments: " + e.getMessage());
        }
    }

    private static void saveDataViaSerialization() {
        try {
            List<Doctor> doctors = doctorStore.searchPerson(Type.DOCTOR);
            List<Patient> patients = patientStore.searchPerson(Type.PATIENT);
            List<Appointment> appointments = appointmentService.viewAllAppointments();

            PersistenceHandler.serializeDoctors(doctors, "doctors.ser");
            PersistenceHandler.serializePatients(patients, "patients.ser");
            PersistenceHandler.serializeAppointments(appointments, "appointments.ser");

            System.out.println("✓ All data saved via serialization!");
        } catch (IOException e) {
            System.out.println("✗ Error saving data: " + e.getMessage());
        }
    }

    private static void loadDataViaSerialization() {
        try {
            List<Doctor> doctors = PersistenceHandler.deserializeDoctors("doctors.ser");
            List<Patient> patients = PersistenceHandler.deserializePatients("patients.ser");

            System.out.println("✓ Loaded " + doctors.size() + " doctors and " +
                    patients.size() + " patients from serialized files!");
        } catch (Exception e) {
            System.out.println("✗ Error loading data: " + e.getMessage());
        }
    }

    private static void searchMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n──────────────── SEARCH OPERATIONS ────────────────");
            System.out.println("1. Search Person by Name");
            System.out.println("2. Search Person by Age");
            System.out.println("3. Search Person by Gender");
            System.out.println("4. Search by Type (Doctor/Patient)");
            System.out.println("5. Back to Main Menu");
            System.out.println("───────────────────────────────────────────────────");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    searchByName();
                    break;
                case 2:
                    searchByAge();
                    break;
                case 3:
                    searchByGender();
                    break;
                case 4:
                    searchByType();
                    break;
                case 5:
                    back = true;
                    break;
                default:
                    System.out.println("✗ Invalid choice.");
            }
        }
    }

    private static void searchByName() {
        scanner.nextLine(); // consume newline
        System.out.print("Enter name to search: ");
        String name = scanner.nextLine();

        List<Doctor> doctors = doctorStore.searchPerson(name);
        List<Patient> patients = patientStore.searchPerson(name);

        System.out.println("\n>>> Search Results <<<");
        if (!doctors.isEmpty()) {
            System.out.println("\nDoctors found:");
            doctors.forEach(System.out::println);
        }
        if (!patients.isEmpty()) {
            System.out.println("\nPatients found:");
            patients.forEach(System.out::println);
        }
        if (doctors.isEmpty() && patients.isEmpty()) {
            System.out.println("No results found.");
        }
    }

    private static void searchByAge() {
        int age = getIntInput("Enter age to search: ");

        List<Doctor> doctors = doctorStore.searchPerson(age);
        List<Patient> patients = patientStore.searchPerson(age);

        System.out.println("\n>>> Search Results <<<");
        if (!doctors.isEmpty()) {
            System.out.println("\nDoctors found:");
            doctors.forEach(System.out::println);
        }
        if (!patients.isEmpty()) {
            System.out.println("\nPatients found:");
            patients.forEach(System.out::println);
        }
        if (doctors.isEmpty() && patients.isEmpty()) {
            System.out.println("No results found.");
        }
    }

    private static void searchByGender() {
        System.out.println("Enter gender (MALE/FEMALE/OTHER): ");
        Gender gender = Gender.valueOf(scanner.next().toUpperCase());

        List<Doctor> doctors = doctorStore.searchPerson(gender);
        List<Patient> patients = patientStore.searchPerson(gender);

        System.out.println("\n>>> Search Results <<<");
        if (!doctors.isEmpty()) {
            System.out.println("\nDoctors found:");
            doctors.forEach(System.out::println);
        }
        if (!patients.isEmpty()) {
            System.out.println("\nPatients found:");
            patients.forEach(System.out::println);
        }
        if (doctors.isEmpty() && patients.isEmpty()) {
            System.out.println("No results found.");
        }
    }

    private static void searchByType() {
        System.out.println("Enter type (DOCTOR/PATIENT): ");
        Type type = Type.valueOf(scanner.next().toUpperCase());

        if (type == Type.DOCTOR) {
            List<Doctor> doctors = doctorStore.searchPerson(type);
            System.out.println("\n>>> Doctors <<<");
            doctors.forEach(System.out::println);
        } else if (type == Type.PATIENT) {
            List<Patient> patients = patientStore.searchPerson(type);
            System.out.println("\n>>> Patients <<<");
            patients.forEach(System.out::println);
        }
    }

    private static void saveAllData() {
        exportDoctorsToCSV();
        exportPatientsToCSV();
        exportAppointmentsToCSV();
        saveDataViaSerialization();
    }

    private static void loadPersistedData() {
        System.out.println("\n>>> Loading persisted data... <<<");

        try {
            File doctorFile = new File(DOCTORS_CSV);
            File patientFile = new File(PATIENTS_CSV);

            if (doctorFile.exists()) {
                importDoctorsFromCSV();
            }
            if (patientFile.exists()) {
                importPatientsFromCSV();
            }

            System.out.println("✓ Data loaded successfully!");
        } catch (Exception e) {
            System.out.println("Note: No previous data found or error loading: " + e.getMessage());
        }
    }

    private static void displaySpecializations() {
        System.out.println("Available Specializations:");
        for (Specialization spec : Specialization.values()) {
            System.out.println("  - " + spec);
        }
        System.out.print("Enter specialization: ");
    }

    private static void displayAppointment(Appointment appointment) {
        System.out.println("\n─".repeat(80));
        System.out.println("Appointment ID: " + appointment.getId());
        System.out.println("Doctor: Dr. " + appointment.getDoctor().getFirstName() +
                " " + appointment.getDoctor().getLastName() +
                " (" + appointment.getDoctor().getSpecialization() + ")");
        System.out.println("Patient: " + appointment.getPatient().getFirstName() +
                " " + appointment.getPatient().getLastName());
        System.out.println("Date & Time: " + appointment.getAppointmentDateTime().format(DATE_TIME_FORMATTER));
        System.out.println("Status: " + appointment.getStatus());
        System.out.println("─".repeat(80));
    }

    private static void displayAppointmentTable(List<Appointment> appointments) {
        System.out.println("─".repeat(120));
        System.out.printf("%-5s %-20s %-20s %-20s %-15s%n",
                "ID", "Doctor", "Patient", "Date & Time", "Status");
        System.out.println("─".repeat(120));
        for (Appointment apt : appointments) {
            System.out.printf("%-5d %-20s %-20s %-20s %-15s%n",
                    apt.getId(),
                    "Dr. " + apt.getDoctor().getFirstName() + " " + apt.getDoctor().getLastName(),
                    apt.getPatient().getFirstName() + " " + apt.getPatient().getLastName(),
                    apt.getAppointmentDateTime().format(DATE_TIME_FORMATTER),
                    apt.getStatus());
        }
        System.out.println("─".repeat(120));
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("✗ Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    private static Long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextLong();
            } catch (InputMismatchException e) {
                System.out.println("✗ Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("✗ Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }
}