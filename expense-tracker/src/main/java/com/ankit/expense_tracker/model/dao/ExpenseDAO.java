package com.ankit.expense_tracker.model.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.ankit.expense_tracker.model.dto.ExpenseDTO;

@Repository
public class ExpenseDAO {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private final String debitWhereClause = " where transac_type='Debit'";
	private final String creditWhereClause = " where transac_type='Credit'";

	public void saveExpense(ExpenseDTO expense) {
		String sql = "INSERT INTO Expense_Transac (TRANSAC_TYPE, AMOUNT, DETAILS, CATEGORY,TRANSAC_DATE) VALUES (?, ?, ?, ?,?)";
		jdbcTemplate.update(sql, expense.getType(), expense.getAmount(), expense.getNotes(), expense.getCategory(),
				new java.sql.Timestamp(expense.getCreatedOn().getTime()));
	}

	public List<ExpenseDTO> fetchExpenses(String type) {
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("Select transac_type, amount, category, transac_date, details from Expense_Transac");
		if (type.equals("Credit")) {
			queryBuilder.append(creditWhereClause);
		} else if (type.equals("Debit")) {
			queryBuilder.append(debitWhereClause);
		}
		queryBuilder.append(" order by transac_date desc");
		RowMapper<ExpenseDTO> expenseResultRowMapper = ((resultSet, rowNum) -> {
			ExpenseDTO result = new ExpenseDTO();
			result.setType(resultSet.getString(1));
			result.setAmount(resultSet.getDouble(2));
			result.setCategory(resultSet.getString(3));
			result.setCreatedOn(resultSet.getDate(4));
			result.setNotes(resultSet.getString(5));
			return result;
		});
		return jdbcTemplate.query(queryBuilder.toString(), expenseResultRowMapper);
	}

}
