
package com.bankingproject.loanservice.service;

import com.bankingproject.loanservice.dto.LoanRequestDTO;
import com.bankingproject.loanservice.dto.RepaymentDTO;
import com.bankingproject.loanservice.exception.ResourceNotFoundException;
import com.bankingproject.loanservice.model.Loan;
import com.bankingproject.loanservice.model.LoanStatus;
import com.bankingproject.loanservice.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class LoanService {

    private final LoanRepository repository;

    public LoanService(LoanRepository repository) {
        this.repository = repository;
    }

    public Loan createLoan(LoanRequestDTO dto) {
        Loan loan = new Loan();
        loan.setCustomerId(dto.customerId);
        loan.setAccountId(dto.accountId);
        loan.setAmount(dto.amount);
        loan.setInterestRate(dto.interestRate);
        loan.setDurationMonths(dto.durationMonths);
        loan.setRemainingAmount(dto.amount);
        loan.setMonthlyPayment(dto.amount / dto.durationMonths);
        loan.setStatus(LoanStatus.PENDING);
        loan.setCreatedAt(LocalDate.now());
        return repository.save(loan);
    }

    public Loan getLoan(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found"));
    }

    public Loan review(Long id) {
        Loan loan = getLoan(id);
        loan.setStatus(LoanStatus.UNDER_REVIEW);
        return repository.save(loan);
    }

    public Loan approve(Long id) {
        Loan loan = getLoan(id);
        loan.setStatus(LoanStatus.APPROVED);
        return repository.save(loan);
    }

    public Loan reject(Long id) {
        Loan loan = getLoan(id);
        loan.setStatus(LoanStatus.REJECTED);
        return repository.save(loan);
    }

    public Loan repay(Long id, RepaymentDTO dto) {
        Loan loan = getLoan(id);
        double remaining = loan.getRemainingAmount() - dto.amount;
        loan.setRemainingAmount(remaining);
        if (remaining <= 0) {
            loan.setStatus(LoanStatus.PAID);
        } else {
            loan.setStatus(LoanStatus.ACTIVE);
        }
        return repository.save(loan);
    }

    public String schedule(Long id) {
        Loan loan = getLoan(id);
        return "Monthly payment = " + loan.getMonthlyPayment()
                + " over " + loan.getDurationMonths() + " months";
    }
}
