package com.smartspend.expense;

import jakarta.persistence.Id;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository repository;
    public ExpenseService(ExpenseRepository repository){
        this.repository=repository;
    }
    public List<Expense> getAllExpenses(){
        return repository.findAll();
    }
    public Expense createExpense(Expense expense){
        return repository.save(expense);
    }
    public Expense getExpenseById( Long id ){
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found with id " + id));
    }
    public void deleteExpense(Long id){
        repository.deleteById(id);
    }
    public Expense updateExpense(Expense expense, Long id){
        Expense existing = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Expense not found"));
        existing.setAmount(expense.getAmount());
        existing.setCategory(expense.getCategory());
        existing.setDate(expense.getDate());
        existing.setDescription(expense.getDescription());
        Expense saved = repository.save(existing);
        return saved;

    }
}
