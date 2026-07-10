package com.splitwise.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder(setterPrefix = "set", builderClassName = "Builder")
public class Expense {
  private long id;
  private String title;
  private String description;
  private long paidBy;
  private SplitStrategy splitStrategy;
}
