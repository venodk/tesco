package org.example.karat;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Karat {

    private static class Appointment {
        public int appointmentId;
        public int doctorId;
        public int patientId;
        public int durationMinutes;
        public AppointmentStatus status;
        public AppointmentType type;

        public Appointment(int appointmentId, int doctorId, int patientId, int durationMinutes, AppointmentStatus status, AppointmentType type) {
            this.appointmentId = appointmentId;
            this.doctorId = doctorId;
            this.patientId = patientId;
            this.durationMinutes = durationMinutes;
            this.status = status;
            this.type = type;
        }
    }

    public enum AppointmentStatus {
        COMPLETED
    }

    public enum AppointmentType {
        FOLLOWUP, EMERGENCY
    }

    List<Appointment> appointmentList = new ArrayList<>();

    public Map<AppointmentType, Double> getAverageAppointmentType(int doctorId) {
        return appointmentList.stream()
                .filter(app -> app.doctorId == doctorId && app.status == AppointmentStatus.COMPLETED)
                .collect(Collectors.groupingBy(app -> app.type, Collectors.averagingInt(app -> app.durationMinutes)));
    }

    public static void main(String[] args) {
        var appointments = new Karat().getAverageAppointmentType(1);
    }
}
