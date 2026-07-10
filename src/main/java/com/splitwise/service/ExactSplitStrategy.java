package com.splitwise.service;

import com.splitwise.dto.SplitRequestDTO;
import com.splitwise.dto.SplitResponseDTO;
import com.splitwise.dto.UserSplitDTO;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

class ExactSplitStrategy implements SplitStrategy {

  private static final BigDecimal ALLOWED_DIFF = BigDecimal.valueOf(0.000001);

  @Override
  public SplitResponseDTO calculateSplit(SplitRequestDTO splitRequestDTO) {
    List<UserSplitDTO> userSplitDTOList = new ArrayList<>();
    BigDecimal totalAmount = splitRequestDTO.getAmount();
    for (Map.Entry<Long, BigDecimal> entry : splitRequestDTO.getUserAmountMap().entrySet()){
      BigDecimal amount = entry.getValue();
      totalAmount = totalAmount.subtract(amount);
      userSplitDTOList.add(
              UserSplitDTO.builder().setUserId(entry.getKey()).setAmountOwed(amount).build());
    }
    if(totalAmount.compareTo(ALLOWED_DIFF) >0){
      throw new IllegalStateException("total amount is not tallying with amount allocated to each user");
    }

    return SplitResponseDTO.builder().setUserSplit(userSplitDTOList).build();
  }
}
