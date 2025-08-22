package com.ashokit.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokit.dtos.ExpenseDTO;
import com.ashokit.entity.Expense;
import com.ashokit.entity.User;
import com.ashokit.repo.ExpenseRepository;

@Service
public class ExpenseService {
	@Autowired
	private ExpenseRepository expenseRepo;
	
	public Expense addExpense(ExpenseDTO dto, User user) {
		Expense exp = new Expense();
		exp.setTitle(dto.getTitle());
		exp.setAmount(dto.getAmount());
		exp.setCategory(dto.getCategory());
		exp.setDate(dto.getDate()!=null ?dto.getDate():LocalDate.now());
		exp.setUser(user);
		return expenseRepo.save(exp);
		
	}
	
	public List<Expense> getExpenses(User user){
		return expenseRepo.findByUser(user);
		
	}



}
