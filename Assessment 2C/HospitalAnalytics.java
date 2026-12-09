import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;

class HospitalAnalytics {
    private final HospitalService hospital;

    HospitalAnalytics(HospitalService hospital) {
        this.hospital = hospital;
    }

    AppointmentStats calculateStatistics(List<Appointment> appointments) {
        long total = appointments.size();
        long booked = appointments.stream().filter(a -> a.status() == AppointmentStatus.BOOKED).count();
        long cancelled = appointments.stream().filter(a -> a.status() == AppointmentStatus.CANCELLED).count();

        Map<String, Long> doctorCounts = appointments.stream().collect(
                Collectors.groupingBy(Appointment::doctorName, Collectors.counting()));
        String busiestDoctor = doctorCounts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No appointments yet");

        return new AppointmentStats(total, booked, cancelled, busiestDoctor, doctorCounts);
    }

    RevenueStats calculateRevenue(List<Appointment> appointments) {
        long revenue = appointments.stream()
                .filter(a -> a.status() == AppointmentStatus.BOOKED)
                .mapToLong(Appointment::fee)
                .sum();
        return new RevenueStats(revenue);
    }

    String createReport(ReportPart statisticsPart, ReportPart revenuePart) {
        if (!(statisticsPart instanceof AppointmentStats stats)
                || !(revenuePart instanceof RevenueStats revenue)) {
            throw new IllegalArgumentException("Unexpected report data.");
        }
        StringBuilder report = new StringBuilder("""
                ========== HOSPITAL REPORT ==========

                Total Appointments  : %d
                Booked Appointments : %d
                Cancelled           : %d
                Total Revenue       : Rs.%d

                Doctor Wise Appointments:
                """.formatted(stats.total(), stats.booked(), stats.cancelled(), revenue.totalRevenue()));

        for (Doctor doctor : hospital.getDoctors()) {
            long count = stats.doctorCounts().getOrDefault(doctor.name(), 0L);
            report.append("%-15s : %d%n".formatted(doctor.name(), count));
        }
        report.append("Busiest Doctor      : ").append(stats.busiestDoctor()).append("\n");
        return report.toString();
    }

    void printReport() {
        List<Appointment> snapshot = hospital.getAppointments();
        print(createReport(calculateStatistics(snapshot), calculateRevenue(snapshot)));
    }

    void printAsyncReport() {
        var snapshot = hospital.getAppointments();
        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            Callable<AppointmentStats> statisticsTask = () -> calculateStatistics(snapshot);
            Callable<RevenueStats> revenueTask = () -> calculateRevenue(snapshot);
            Future<AppointmentStats> statisticsFuture = executor.submit(statisticsTask);
            Future<RevenueStats> revenueFuture = executor.submit(revenueTask);

            CompletableFuture.supplyAsync(() -> {
                try {
                    return createReport(statisticsFuture.get(), revenueFuture.get());
                } catch (Exception exception) {
                    throw new IllegalStateException("Could not generate the report", exception);
                }
            }, executor)
                    .thenApply(report -> "ASYNC REPORT\n" + report)
                    .thenAccept(this::print)
                    .join();
        } finally {
            executor.shutdown();
        }
    }

    private void print(String report) {
        System.out.println(report);
        System.out.println("Report Generated Successfully!");
    }
}
