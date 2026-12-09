import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class HospitalAppointmentApp {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final DateTimeFormatter DISPLAY_DATE = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter DISPLAY_TIME = DateTimeFormatter.ofPattern("hh:mm a");

    private final HospitalService hospital = new HospitalService();
    private final HospitalAnalytics analytics = new HospitalAnalytics(hospital);

    public static void main(String[] args) {
        new HospitalAppointmentApp().run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter Your Choice: ");
            switch (choice) {
                case 1 -> displayDoctors(hospital.getDoctors());
                case 2 -> searchDoctors();
                case 3 -> searchPatient();
                case 4 -> bookAppointment();
                case 5 -> displayAppointments(hospital.getAppointments());
                case 6 -> searchAppointment();
                case 7 -> cancelAppointment();
                case 8 -> displayAppointments(hospital.appointmentsForDate(LocalDate.now()));
                case 9 -> analytics.printReport();
                case 10 -> analytics.printAsyncReport();
                case 11 -> running = false;
                case 12 -> displayDoctors(hospital.doctorsAboveFee(600));
                case 13 -> displayDoctors(hospital.doctorsSortedByFee());
                default -> System.out.println("Please enter a number from 1 to 13.");
            }
        }
        System.out.println("Thank you for using the Hospital Appointment System.");
    }

    private void showMenu() {
        System.out.println("""

                =====================================
                 HOSPITAL APPOINTMENT MANAGEMENT
                =====================================
                1. Display All Doctors
                2. Search Doctor By Specialization
                3. Search Patient By ID
                4. Book Appointment
                5. Display All Appointments
                6. Search Appointment By ID
                7. Cancel Appointment
                8. Display Today's Appointments
                9. Generate Hospital Report
                10. Generate Async Report
                11. Exit
                12. Doctors With Fee Above Rs.600
                13. Sort Doctors By Consultation Fee
                """);
    }

    private void searchDoctors() {
        String specialization = readText("Enter specialization: ");
        List<Doctor> matches = hospital.findDoctorsBySpecialization(specialization);
        if (matches.isEmpty()) {
            System.out.println("No doctor found for that specialization.");
        } else {
            displayDoctors(matches);
        }
    }

    private void searchPatient() {
        int patientId = readInt("Enter Patient ID: ");
        hospital.findPatient(patientId).ifPresentOrElse(
                patient -> System.out.printf("Patient ID: %d | Name: %s | Age: %d | Phone: %s%n",
                        patient.id(), patient.name(), patient.age(), patient.phone()),
                () -> System.out.println("Patient ID not found."));
    }

    private void bookAppointment() {
        System.out.println("========== BOOK APPOINTMENT ==========");
        int patientId = readInt("Enter Patient ID: ");
        int doctorId = readInt("Enter Doctor ID: ");
        LocalDate date = readDate("Enter Date (yyyy-MM-dd): ");
        LocalTime time = readTime("Enter Time (HH:mm): ");

        Optional<Appointment> result = hospital.bookAppointment(patientId, doctorId, date, time);
        if (result.isPresent()) {
            displayAppointment(result.get());
            System.out.println("Appointment booked successfully!");
        } else {
            System.out.println("Could not book appointment. Check the patient and doctor IDs, or choose another slot.");
        }
    }

    private void searchAppointment() {
        int id = readInt("Enter Appointment ID: ");
        hospital.findAppointment(id).ifPresentOrElse(
                this::displayAppointment,
                () -> System.out.println("Appointment ID not found."));
    }

    private void cancelAppointment() {
        int id = readInt("Enter Appointment ID to cancel: ");
        if (hospital.cancelAppointment(id)) {
            System.out.println("Appointment cancelled.");
        } else {
            System.out.println("Appointment not found or it was already cancelled.");
        }
    }

    private void displayDoctors(List<Doctor> doctors) {
        if (doctors.isEmpty()) {
            System.out.println("No doctors to display.");
            return;
        }
        Consumer<Doctor> printer = doctor -> System.out.printf("ID: %d | %-10s | %-15s | Fee: Rs.%d%n",
                doctor.id(), doctor.name(), doctor.specialization(), doctor.fee());
        doctors.forEach(printer);
    }

    private void displayAppointments(List<Appointment> appointments) {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        appointments.forEach(this::displayAppointment);
    }

    private void displayAppointment(Appointment appointment) {
        Function<Appointment, String> summary = a -> """
                Appointment ID  : %d
                Patient Name    : %s
                Doctor Name     : %s
                Appointment     : %s
                Time            : %s
                Consultation Fee: Rs.%d
                Status          : %s
                -------------------------------------
                """.formatted(a.id(), a.patientName(), a.doctorName(),
                a.date().format(DISPLAY_DATE), a.time().format(DISPLAY_TIME), a.fee(), a.status());
        System.out.print(summary.apply(appointment));
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String value = SCANNER.nextLine().strip();
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        String value = SCANNER.nextLine().strip();
        return value.isBlank() ? "" : value;
    }

    private LocalDate readDate(String prompt) {
        Supplier<LocalDate> today = LocalDate::now;
        while (true) {
            try {
                String value = readText(prompt);
                return value.isBlank() ? today.get() : LocalDate.parse(value);
            } catch (DateTimeParseException exception) {
                System.out.println("Use the date format yyyy-MM-dd.");
            }
        }
    }

    private LocalTime readTime(String prompt) {
        while (true) {
            try {
                return LocalTime.parse(readText(prompt));
            } catch (DateTimeParseException exception) {
                System.out.println("Use the time format HH:mm, for example 10:30.");
            }
        }
    }
}
