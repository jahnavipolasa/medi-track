package entity;

import constants.Constants;
import java.time.LocalDateTime;

public class Bill {
    private Long id;
    private Appointment appointment;
    private double baseAmount;
    private double tax;
    private double totalAmount;
    private LocalDateTime generatedAt;
    private LocalDateTime paidAt;

    public Bill(Long id, Appointment appointment, double baseAmount) {
        this.id = id;
        this.appointment = appointment;
        this.baseAmount = baseAmount;
        this.tax = 0.0;
        this.totalAmount = 0.0;;
        this.generatedAt = LocalDateTime.now();
    }

    public void calculate() {
        this.tax = (baseAmount * Constants.DEFAULT_TAX_RATE) + Constants.FIXED_TAX;
        this.totalAmount = baseAmount + tax + Constants.PLATFORM_CHARGES;
    }

    public Long getId() {
        return id;
    }

    public Appointment getAppointment() {
        return appointment;
    }

    public double getBaseAmount() {
        return baseAmount;
    }

    public double getTax() {
        return tax;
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
}
