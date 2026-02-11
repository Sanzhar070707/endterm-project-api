package org.example.repository;

import org.example.model.Payment;
import org.springframework.stereotype.Repository; // <--- добавляем импорт

import java.util.ArrayList;
import java.util.List;

@Repository   // <--- добавляем аннотацию
public class PaymentRepository {
    private final List<Payment> payments = new ArrayList<>();

    // CREATE
    public void create(Payment payment) {
        payments.add(payment);
    }

    // READ ALL
    public List<Payment> getAll() {
        return payments;
    }

    // READ BY ID
    public Payment getById(int id) {
        return payments.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // UPDATE
    public void update(int id, Payment payment) {
        Payment existing = getById(id);
        if (existing != null) {
            payments.remove(existing);
            payments.add(payment);
        }
    }

    // DELETE
    public void delete(int id) {
        payments.removeIf(p -> p.getId() == id);
    }
}