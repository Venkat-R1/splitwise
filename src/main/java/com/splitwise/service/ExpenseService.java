package com.splitwise.service;

import com.splitwise.dto.ExpenseCreateRequestDTO;

public interface ExpenseService {

    void createExpense(ExpenseCreateRequestDTO expenseCreateRequestDTO);

}
