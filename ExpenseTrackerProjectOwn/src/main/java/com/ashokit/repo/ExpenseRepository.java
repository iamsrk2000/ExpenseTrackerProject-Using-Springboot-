package com.ashokit.repo;

import java.util.List;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashokit.entity.Expense;
import com.ashokit.entity.User;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense,Long> {
	
	List<Expense> findByUser(User user);

}
