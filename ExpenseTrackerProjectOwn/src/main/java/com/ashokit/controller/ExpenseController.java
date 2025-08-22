package com.ashokit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.dtos.ExpenseDTO;
import com.ashokit.entity.Expense;
import com.ashokit.entity.User;
import com.ashokit.service.ExpenseService;
import com.ashokit.service.UserService;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
	
	@Autowired
	private ExpenseService expenseService;
	
	@Autowired
	private UserService userService;
	
	@PostMapping
	public Expense addExpense(@RequestBody ExpenseDTO dto) {
		User user = userService.getCurrentUser();
		return expenseService.addExpense(dto, user);
		
	}
	
	@GetMapping
	public List<Expense> getAllExpenses(){
		User user = userService.getCurrentUser();
		return expenseService.getExpenses(user);
			
	}
	

}
