package com.smartspend.expense;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    private final ExpenseService service;
    public ExpenseController(ExpenseService service){
        this.service = service;
    }
    @GetMapping
    public List<Expense> getAllExpenses(){
        return service.getAllExpenses();
    }
    @GetMapping ("/{id}")
    public Expense getExpensesById(@PathVariable Long id){
        return service.getExpenseById(id);
    }
    @PostMapping
    public Expense createExpense(@RequestBody Expense expense){
        return service.createExpense(expense);
    }
    @PutMapping("/{id}")
    public Expense updateExpense(@RequestBody Expense expense, @PathVariable Long id){
        return service.updateExpense(expense,id);

    }
    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id ){
        service.deleteExpense(id);
    }



}
