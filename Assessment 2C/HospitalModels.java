import java.time.LocalDate;
import java.time.LocalTime;

record Doctor(int id, String name, String specialization, int fee) { }

record Patient(int id, String name, int age, String phone) { }

enum AppointmentStatus {
    BOOKED,
    CANCELLED
}

record Appointment(
        int id,
        String patientName,
        String doctorName,
        LocalDate date,
        LocalTime time,
        int fee,
        AppointmentStatus status) {

    Appointment withStatus(AppointmentStatus newStatus) {
        return new Appointment(id, patientName, doctorName, date, time, fee, newStatus);
    }
}

sealed interface ReportPart permits AppointmentStats, RevenueStats { }

record AppointmentStats(
        long total,
        long booked,
        long cancelled,
        String busiestDoctor,
        java.util.Map<String, Long> doctorCounts) implements ReportPart { }

record RevenueStats(long totalRevenue) implements ReportPart { }
