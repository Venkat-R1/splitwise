package com.splitwise.dto;

import com.splitwise.model.SplitStrategy;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.extern.jackson.Jacksonized;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Jacksonized
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder(setterPrefix = "set", builderClassName = "Builder")
public class ExpenseCreateRequestDTO {
    private BigDecimal amount;
    private SplitStrategy splitStrategy;
    private List<Long> userIdList;
}
