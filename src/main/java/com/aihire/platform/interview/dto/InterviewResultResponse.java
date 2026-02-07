package com.aihire.platform.interview.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class InterviewResultResponse {
    private Double technicalScore;
    private Double communicationScore;
    private String hireRecommendation;
    private String evaluationJson;
}
