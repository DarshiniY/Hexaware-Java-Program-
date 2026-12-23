package com.hospital;

public class Appointment {

    private int appointmentId;
    private int patientId;
    private String patientName;
    private String urgency;
    private int priority;
    private int arrivalTime;

    public Appointment(int appointmentId, int patientId,
            String patientName, String urgency,
            int arrivalTime) {

        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.patientName = patientName;
        this.urgency = urgency;
        this.arrivalTime = arrivalTime;

        if (urgency.equals("CRITICAL")) {
            priority = 1;
        } else if (urgency.equals("HIGH")) {
            priority = 2;
        } else if (urgency.equals("MEDIUM")) {
            priority = 3;
        } else {
            priority = 4;
        }
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getUrgency() {
        return urgency;
    }

    public int getPriority() {
        return priority;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    @Override
    public String toString() {
        return "Appointment ID: " + appointmentId
                + " | Patient: " + patientName
                + " | Urgency: " + urgency
                + " | Arrival Time: " + arrivalTime;
    }
}