package com.example;

import com.example.dao.*;
import com.example.model.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class MainApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final UserDao userDao = new UserDao();
    private static final PatientDao patientDao = new PatientDao();
    private static final DoctorDao doctorDao = new DoctorDao();
    private static final AppointmentDao appointmentDao = new AppointmentDao();
    private static final PrescriptionDao prescriptionDao = new PrescriptionDao();

    public static void main(String[] args) {
        try {
            // seed initial data
            SeedData.seed();

            System.out.println("=== Hospital Management CLI ===");
            boolean running = true;
            while (running) {
                System.out.println("\n1) Login  2) Exit");
                System.out.print("Choose: ");
                String choice = sc.nextLine().trim();
                switch (choice) {
                    case "1":
                        loginFlow();
                        break;
                    case "2":
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid");
                }
            }
        } finally {
            HibernateUtil.shutdown();
            System.out.println("Shutdown complete.");
        }
    }

    private static void loginFlow() {
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine().trim();

        User user = userDao.authenticate(username, password);
        if (user == null) {
            System.out.println("Invalid credentials.");
            return;
        }

        System.out.println("Welcome " + user.getUsername() + " (" + user.getRole() + ")");
        switch (user.getRole()) {
            case PATIENT:
                patientMenu(user);
                break;
            case DOCTOR:
                doctorMenu(user);
                break;
            case ADMIN:
                adminMenu(user);
                break;
        }
    }

    // ---------------- Patient ----------------
    private static void patientMenu(User user) {
        Optional<Patient> op = patientDao.findByUser(user);
        if (op.isEmpty()) {
            System.out.println("Patient profile not found.");
            return;
        }
        Patient patient = op.get();

        boolean loop = true;
        while (loop) {
            System.out.println("\n--- Patient Menu ---");
            System.out.println("1) View Prescriptions");
            System.out.println("2) List Doctors");
            System.out.println("3) Book Appointment");
            System.out.println("4) View My Appointments");
            System.out.println("5) Logout");
            System.out.print("Choose: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1":
                    List<Prescription> pres = prescriptionDao.findByPatient(patient);
                    if (pres.isEmpty())
                        System.out.println("No prescriptions.");
                    else
                        pres.forEach(System.out::println);
                    break;
                case "2":
                    System.out.print("Filter by speciality (blank for all): ");
                    String sp = sc.nextLine().trim();
                    List<Doctor> doctors = sp.isBlank() ? doctorDao.findAll() : doctorDao.findBySpeciality(sp);
                    doctors.forEach(
                            d -> System.out.println(d.getId() + ") " + d.getName() + " - " + d.getSpeciality()));
                    break;
                case "3":
                    System.out.print("Enter doctor id: ");
                    int did = Integer.parseInt(sc.nextLine().trim());
                    Optional<Doctor> opD = doctorDao.findById(did);
                    if (opD.isEmpty()) {
                        System.out.println("Doctor not found.");
                        break;
                    }
                    Doctor doc = opD.get();
                    System.out.print("Enter datetime (yyyy-MM-dd HH:mm): ");
                    String dtStr = sc.nextLine().trim();
                    LocalDateTime dt;
                    try {
                        dt = LocalDateTime.parse(dtStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                    } catch (Exception ex) {
                        System.out.println("Bad date format.");
                        break;
                    }
                    boolean free = appointmentDao.isDoctorAvailable(doc, dt);
                    if (!free) {
                        System.out.println("Slot not available.");
                        break;
                    }
                    Appointment ap = new Appointment(patient, doc, dt);
                    appointmentDao.save(ap);
                    System.out.println("Appointment requested (pending).");
                    break;
                case "4":
                    List<Appointment> myAp = appointmentDao.findByPatient(patient);
                    if (myAp.isEmpty())
                        System.out.println("No appointments.");
                    else
                        myAp.forEach(System.out::println);
                    break;
                case "5":
                    loop = false;
                    break;
                default:
                    System.out.println("Invalid");
            }
        }
    }

    // ---------------- Doctor ----------------
    private static void doctorMenu(User user) {
        Optional<Doctor> op = doctorDao.findByUser(user);
        if (op.isEmpty()) {
            System.out.println("Doctor profile not found.");
            return;
        }
        Doctor doctor = op.get();

        boolean loop = true;
        while (loop) {
            System.out.println("\n--- Doctor Menu ---");
            System.out.println("1) View Pending Appointments");
            System.out.println("2) Approve Appointment");
            System.out.println("3) Add Prescription for Patient");
            System.out.println("4) View My Appointments");
            System.out.println("5) Logout");
            System.out.print("Choose: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1":
                    List<Appointment> pending = appointmentDao.findPendingByDoctor(doctor);
                    if (pending.isEmpty())
                        System.out.println("No pending appointments.");
                    else
                        pending.forEach(System.out::println);
                    break;
                case "2":
                    System.out.print("Enter appointment id to approve: ");
                    int aid = Integer.parseInt(sc.nextLine().trim());
                    Optional<Appointment> apOp = appointmentDao.findById(aid);
                    if (apOp.isEmpty()) {
                        System.out.println("Appointment not found.");
                        break;
                    }
                    Appointment ap = apOp.get();
                    if (!ap.getDoctor().getId().equals(doctor.getId())) {
                        System.out.println("Not your appointment.");
                        break;
                    }
                    ap.setApproved(true);
                    appointmentDao.save(ap);
                    System.out.println("Appointment approved.");
                    break;
                case "3":
                    System.out.print("Enter patient id: ");
                    int pid = Integer.parseInt(sc.nextLine().trim());
                    Optional<Patient> pOp = patientDao.findById(pid);
                    if (pOp.isEmpty()) {
                        System.out.println("Patient not found.");
                        break;
                    }
                    Patient patient = pOp.get();
                    System.out.print("Medicine (comma-separated): ");
                    String med = sc.nextLine().trim();
                    System.out.print("Dosage (e.g., '2 times/day'): ");
                    String dosage = sc.nextLine().trim();
                    System.out.print("Next visit date (yyyy-MM-dd) or blank: ");
                    String nv = sc.nextLine().trim();
                    Prescription pres = new Prescription(patient, doctor, med, dosage, nv);
                    prescriptionDao.save(pres);
                    System.out.println("Prescription saved.");
                    break;
                case "4":
                    List<Appointment> myAp = appointmentDao.findByDoctor(doctor);
                    if (myAp.isEmpty())
                        System.out.println("No appointments.");
                    else
                        myAp.forEach(System.out::println);
                    break;
                case "5":
                    loop = false;
                    break;
                default:
                    System.out.println("Invalid");
            }
        }
    }

    // ---------------- Admin ----------------
    private static void adminMenu(User user) {
        boolean loop = true;
        while (loop) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1) List Patients");
            System.out.println("2) List Doctors");
            System.out.println("3) Create Patient & User");
            System.out.println("4) Create Doctor & User");
            System.out.println("5) Logout");
            System.out.print("Choose: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1":
                    List<Patient> patients = patientDao.findAll();
                    if (patients.isEmpty())
                        System.out.println("No patients.");
                    else
                        patients.forEach(System.out::println);
                    break;
                case "2":
                    List<Doctor> doctors = doctorDao.findAll();
                    if (doctors.isEmpty())
                        System.out.println("No doctors.");
                    else
                        doctors.forEach(System.out::println);
                    break;
                case "3":
                    System.out.print("username for patient user: ");
                    String puser = sc.nextLine().trim();
                    System.out.print("password: ");
                    String ppass = sc.nextLine().trim();
                    System.out.print("patient name: ");
                    String pname = sc.nextLine().trim();
                    System.out.print("patient age: ");
                    int page = Integer.parseInt(sc.nextLine().trim());
                    User pu = new User(puser, ppass, User.Role.PATIENT);
                    userDao.save(pu);
                    Patient p = new Patient(pname, page, pu);
                    patientDao.save(p);
                    System.out.println("Patient created with id: " + p.getId());
                    break;
                case "4":
                    System.out.print("username for doctor user: ");
                    String duser = sc.nextLine().trim();
                    System.out.print("password: ");
                    String dpass = sc.nextLine().trim();
                    System.out.print("doctor name: ");
                    String dname = sc.nextLine().trim();
                    System.out.print("speciality: ");
                    String spec = sc.nextLine().trim();
                    User du = new User(duser, dpass, User.Role.DOCTOR);
                    userDao.save(du);
                    Doctor doc = new Doctor(dname, spec, du);
                    doctorDao.save(doc);
                    System.out.println("Doctor created with id: " + doc.getId());
                    break;
                case "5":
                    loop = false;
                    break;
                default:
                    System.out.println("Invalid");
            }
        }
    }
}
