package com.splitwise.service;

import com.splitwise.dto.SplitRequestDTO;
import com.splitwise.dto.SplitResponseDTO;
import com.splitwise.dto.UserSplitDTO;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class PercentageSplitStrategy implements SplitStrategy {

  private static final BigDecimal PERCENTAGE_DIVISOR = BigDecimal.valueOf(100);
  private static final BigDecimal ALLOWED_DIFF = BigDecimal.valueOf(0.000001);

  @Override
  public SplitResponseDTO calculateSplit(SplitRequestDTO splitRequestDTO) {
    List<UserSplitDTO> userSplitDTOList = new ArrayList<>();
    BigDecimal totalAmount = splitRequestDTO.getAmount();
    BigDecimal remainingAmount = splitRequestDTO.getAmount();
    for (Map.Entry<Long, BigDecimal> entry : splitRequestDTO.getUserAmountMap().entrySet()) {
      BigDecimal amount =
          totalAmount.multiply(entry.getValue().divide(PERCENTAGE_DIVISOR, RoundingMode.FLOOR));
      remainingAmount = remainingAmount.subtract(amount);
      userSplitDTOList.add(
          UserSplitDTO.builder().setUserId(entry.getKey()).setAmountOwed(amount).build());
    }
    if (remainingAmount.compareTo(ALLOWED_DIFF) > 0) {
      throw new IllegalStateException(
          "total amount is not tallying with amount allocated to each user");
    }
    return SplitResponseDTO.builder().setUserSplit(userSplitDTOList).build();
  }
}
