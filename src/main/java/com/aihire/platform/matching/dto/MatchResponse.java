package com.aihire.platform.matching.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MatchResponse {
    private Double matchScore;
    private String matchJson;
}
