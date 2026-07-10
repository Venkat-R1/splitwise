package com.splitwise.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder(setterPrefix = "set", builderClassName = "Builder")
public class SplitRequestDTO {
  private List<Long> userIdList;
  private BigDecimal amount;
  private Map<Long, BigDecimal> userAmountMap;
  private Map<Long, BigDecimal> userPercentageMap;
}
