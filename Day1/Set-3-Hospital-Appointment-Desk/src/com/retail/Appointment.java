package com.retail;

import java.time.LocalDateTime;

public class Appointment {
    private String appointmentId;
    private String patientId;
    private String doctorId;
    private int urgency;
    private LocalDateTime arrivalTime;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Appointment(String appointmentId, String patientId,
            String doctorId, int urgency, LocalDateTime arrivalTime,
            LocalDateTime startTime, LocalDateTime endTime) {

        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.urgency = urgency;
        this.arrivalTime = arrivalTime;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public int getUrgency() {
        return urgency;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    @Override
    public String toString() {
        return appointmentId + " | " + patientId + " | " + doctorId
                + " | Urgency: " + urgency + " | Arrival: "
                + arrivalTime + " | Slot: " + startTime;
    }
}