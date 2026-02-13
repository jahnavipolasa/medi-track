package entity;

import java.time.LocalDateTime;

public final class BillSummary {
    private final Long billId;
    private final Long appointmentId;
    private final String patientName;
    private final String doctorName;
    private final double baseAmount;
    private final double tax;
    private final double totalAmount;
    private final LocalDateTime generatedAt;
    private final LocalDateTime paidAt;

    public BillSummary(Bill bill) {

        this.billId = bill.getId();
        this.appointmentId = bill.getAppointment().getId();
        this.patientName = bill.getAppointment().getPatient().getFirstName();
        this.doctorName = bill.getAppointment().getDoctor().getFirstName();
        this.baseAmount = bill.getBaseAmount();
        this.tax = bill.getTax();
        this.totalAmount = bill.getTotalAmount();
        this.generatedAt = bill.getGeneratedAt();
        this.paidAt = bill.getPaidAt();
    }

    public Long getBillId() {
        return billId;
    }

    public Long getAppointmentId() {
        return appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }

    public LocalDateTime getPaidAt() {
        return paidAt;
    }

    @Override
    public String toString() {
        return "BillSummary{" +
                "billId=" + billId +
                ", appointmentId=" + appointmentId +
                ", patientName='" + patientName + '\'' +
                ", doctorName='" + doctorName + '\'' +
                ", totalAmount=" + totalAmount +
                ", generatedAt=" + generatedAt +
                ", paidAt=" + paidAt + '}';
    }
}
