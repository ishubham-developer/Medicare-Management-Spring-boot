package com.example.demo.service;

import com.example.demo.models.Bill;
import com.example.demo.repository.BillRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    private static final Logger logger = LoggerFactory.getLogger(BillService.class);
    private final BillRepository billRepository;

    public BillService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    public List<Bill> getAllBills() {
        try {
            logger.info("Fetching all bills");
            return billRepository.findAll();
        } catch (Exception e) {
            logger.error("An error occurred while fetching all bills", e);
            return List.of();
        }
    }

    public Bill getBillById(Long id) {
        try {
            Optional<Bill> bill = billRepository.findById(id);
            return bill.orElse(null);
        } catch (Exception e) {
            logger.error("An error occurred while fetching bill with id {}", id, e);
            return null;
        }
    }

    public Bill createBill(Bill bill) {
        try {
            return billRepository.save(bill);
        } catch (Exception e) {
            logger.error("An error occurred while creating bill", e);
            return null;
        }
    }

    public boolean deleteBill(Long id) {
        try {
            if (billRepository.existsById(id)) {
                billRepository.deleteById(id);
                return true;
            }
            return false;
        } catch (Exception e) {
            logger.error("An error occurred while deleting bill with id {}", id, e);
            return false;
        }
    }

    public Bill updateBill(Long id, Bill updatedBill) {
        try {
            Optional<Bill> existingBill = billRepository.findById(id);

            if (existingBill.isPresent()) {
                Bill bill = existingBill.get();
                bill.setPatientId(updatedBill.getPatientId());
                bill.setAmount(updatedBill.getAmount());
                bill.setStatus(updatedBill.getStatus());
                return billRepository.save(bill);
            }

            logger.warn("Bill with id {} not found", id);
            return null;
        } catch (Exception e) {
            logger.error("An error occurred while updating bill with id {}", id, e);
            return null;
        }
    }
}
