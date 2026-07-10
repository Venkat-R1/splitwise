package com.splitwise.service;

import com.splitwise.dto.SplitRequestDTO;
import com.splitwise.dto.SplitResponseDTO;
import com.splitwise.dto.UserSplitDTO;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.stream.Collectors;

public class EqualSplitStrategy implements SplitStrategy {

  @Override
  public SplitResponseDTO calculateSplit(SplitRequestDTO splitRequestDTO) {
    BigDecimal totalAmount = splitRequestDTO.getAmount();
    int userCount = splitRequestDTO.getUserIdList().size();
    BigDecimal splitAmount = totalAmount.divide(BigDecimal.valueOf(userCount), RoundingMode.FLOOR);
    List<UserSplitDTO> userSplitDTOList =
        splitRequestDTO.getUserIdList().stream()
            .map(
                userId ->
                    UserSplitDTO.builder().setUserId(userId).setAmountOwed(splitAmount).build())
            .collect(Collectors.toList());
    return SplitResponseDTO.builder().setUserSplit(userSplitDTOList).build();
  }
}
