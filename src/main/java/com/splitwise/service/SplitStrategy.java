package com.splitwise.service;

import com.splitwise.dto.SplitRequestDTO;
import com.splitwise.dto.SplitResponseDTO;

public interface SplitStrategy {

    SplitResponseDTO calculateSplit(SplitRequestDTO splitRequestDTO);

}
