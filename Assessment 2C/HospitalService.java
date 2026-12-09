import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

class HospitalService {
    private final List<Doctor> doctors = List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    private final Map<Integer, Patient> patients = Map.of(
            201, new Patient(201, "Rahul", 28, "9876543210"),
            202, new Patient(202, "Ananya", 34, "9876543211"),
            203, new Patient(203, "Vikram", 41, "9876543212"),
            204, new Patient(204, "Meera", 25, "9876543213")
    );

    private final List<Appointment> appointments = new ArrayList<>();
    private final AtomicInteger nextAppointmentId = new AtomicInteger(5001);

    List<Doctor> getDoctors() {
        return doctors;
    }

    List<Doctor> findDoctorsBySpecialization(String specialization) {
        Predicate<Doctor> matchesSpecialization = doctor ->
                doctor.specialization().equalsIgnoreCase(specialization.strip());
        return doctors.stream().filter(matchesSpecialization).toList();
    }

    Optional<Patient> findPatient(int patientId) {
        return Optional.ofNullable(patients.get(patientId));
    }
    List<Doctor> doctorsAboveFee(int fee) {
        return doctors.stream().filter(doctor -> doctor.fee() > fee).toList();
    }
    List<Doctor> doctorsSortedByFee() {
        return doctors.stream().sorted(Comparator.comparingInt(Doctor::fee)).toList();
    }
    List<Appointment> getAppointments() {
        return List.copyOf(appointments);
    }
    Optional<Appointment> findAppointment(int appointmentId) {
        return appointments.stream().filter(a -> a.id() == appointmentId).findFirst();
    }
    
    Optional<Appointment> bookAppointment(int patientId, int doctorId, LocalDate date, LocalTime time) {
        Optional<Patient> patient = findPatient(patientId);
        Optional<Doctor> doctor = doctors.stream().filter(d -> d.id() == doctorId).findFirst();

        if (patient.isEmpty() || doctor.isEmpty()) {
            return Optional.empty();
        }

        Doctor selectedDoctor = doctor.get();
        boolean slotTaken = appointments.stream().anyMatch(existing ->
                existing.status() == AppointmentStatus.BOOKED
                        && existing.doctorName().equals(selectedDoctor.name())
                        && existing.date().equals(date)
                        && existing.time().equals(time));
        if (slotTaken) {
            return Optional.empty();
        }

        Appointment appointment = new Appointment(
                nextAppointmentId.getAndIncrement(), patient.get().name(), selectedDoctor.name(),
                date, time, selectedDoctor.fee(), AppointmentStatus.BOOKED);
        appointments.add(appointment);
        return Optional.of(appointment);
    }

    boolean cancelAppointment(int appointmentId) {
        for (int i = 0; i < appointments.size(); i++) {
            Appointment appointment = appointments.get(i);
            if (appointment.id() == appointmentId && appointment.status() == AppointmentStatus.BOOKED) {
                appointments.set(i, appointment.withStatus(AppointmentStatus.CANCELLED));
                return true;
            }
        }
        return false;
    }

    List<Appointment> appointmentsForDate(LocalDate date) {
        return appointments.stream().filter(a -> a.date().equals(date)).toList();
    }
}
