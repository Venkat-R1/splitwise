package com.splitwise.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder(setterPrefix = "set", builderClassName = "Builder")
public class Balance {
  private long id;
  private BigDecimal toPay;
  private BigDecimal toGet;
}
