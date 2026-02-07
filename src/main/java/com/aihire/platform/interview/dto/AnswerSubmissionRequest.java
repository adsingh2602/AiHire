package com.aihire.platform.interview.dto;

import lombok.Data;
import java.util.List;

@Data
public class AnswerSubmissionRequest {
    private List<String> answers;
}
