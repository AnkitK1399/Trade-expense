package com.ankit.expense_tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ankit.expense_tracker.model.dao.ExpenseDAO;
import com.ankit.expense_tracker.model.dto.ExpenseDTO;

@RestController
@RequestMapping("/v1/expense")
public class ExpenseController {

	@Autowired
	private ExpenseDAO expenseDAO;

	@PostMapping
	public ResponseEntity<Void> saveExpense(@RequestBody ExpenseDTO expense) {
		expenseDAO.saveExpense(expense);
		return ResponseEntity.accepted().build();
	}

	@GetMapping
	public ResponseEntity<List<ExpenseDTO>> getExpense(@RequestParam("type") String type,
			@RequestParam("days") Integer days) {
		return ResponseEntity.ok(expenseDAO.fetchExpenses(type));
	}

}
