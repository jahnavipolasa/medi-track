package service;

import entity.Bill;
import entity.BillSummary;
import exception.InvalidDataException;

public class BillSummaryGenerationService {
    public BillSummary generateSummary(Bill bill) throws InvalidDataException {

        if (bill == null) {
            throw new InvalidDataException("Bill details is invalid!!!");
        }

        return new BillSummary(bill);
    }
}
