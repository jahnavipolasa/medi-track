package service;

import entity.Appointment;
import entity.Bill;
import exception.AppointmentFoundNotException;

public class BillGenerationService {
    public Bill generateBill(Long billId, Appointment appointment, double baseAmount) throws AppointmentFoundNotException {

        if (appointment == null) {
            throw new AppointmentFoundNotException("Appointment is not found!!!");
        }

        Bill bill = new Bill(billId, appointment, baseAmount);

        bill.calculate();

        return bill;
    }
}
