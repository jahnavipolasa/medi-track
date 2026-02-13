package util;

import entity.Appointment;
import entity.Doctor;
import entity.Patient;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PersistenceHandler {

    public static void serializeDoctors(List<Doctor> doctors, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(doctors);
        }
    }

    public static List<Doctor> deserializeDoctors(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Doctor>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        }
    }

    public static void serializePatients(List<Patient> patients, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(patients);
        }
    }

    public static List<Patient> deserializePatients(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Patient>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        }
    }

    public static void serializeAppointments(List<Appointment> appointments, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(appointments);
        }
    }

    public static List<Appointment> deserializeAppointments(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<Appointment>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        }
    }

    public static class SystemData implements Serializable {
        private static final long serialVersionUID = 1L;

        public List<Doctor> doctors;
        public List<Patient> patients;
        public List<Appointment> appointments;
        public Long lastGeneratedId;

        public SystemData(List<Doctor> doctors, List<Patient> patients,
                          List<Appointment> appointments, Long lastGeneratedId) {
            this.doctors = doctors;
            this.patients = patients;
            this.appointments = appointments;
            this.lastGeneratedId = lastGeneratedId;
        }
    }

    public static void saveSystemData(SystemData data, String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(data);
        }
    }

    public static SystemData loadSystemData(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (SystemData) ois.readObject();
        } catch (FileNotFoundException e) {
            return null;
        }
    }
}