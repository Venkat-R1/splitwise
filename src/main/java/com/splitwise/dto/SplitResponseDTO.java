package com.splitwise.dto;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder(setterPrefix = "set", builderClassName = "Builder")
public class SplitResponseDTO {
    private List<UserSplitDTO> userSplit;
}

