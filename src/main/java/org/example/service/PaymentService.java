package org.example.service;

import org.example.model.Payment;
import org.example.repository.PaymentRepository;
import org.example.exception.InvalidInputException;
import org.example.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository = new PaymentRepository();

    // CREATE
    public void addPayment(Payment payment) {
        try {
            payment.validate();
            paymentRepository.create(payment);
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException(e.getMessage());
        }
    }

    // READ ALL
    public List<Payment> getAllPayments() {
        return paymentRepository.getAll();
    }

    // READ BY ID
    public Payment getPaymentById(int id) {
        Payment payment = paymentRepository.getById(id);
        if (payment == null) {
            throw new ResourceNotFoundException("Payment with ID " + id + " not found");
        }
        return payment;
    }

    // UPDATE
    public void updatePayment(int id, Payment payment) {
        try {
            payment.validate();
            paymentRepository.update(id, payment);
        } catch (IllegalArgumentException e) {
            throw new InvalidInputException(e.getMessage());
        }
    }

    // DELETE
    public void deletePayment(int id) {
        paymentRepository.delete(id);
    }
}