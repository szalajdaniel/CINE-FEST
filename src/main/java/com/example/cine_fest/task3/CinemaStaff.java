package com.example.cine_fest.task3;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class CinemaStaff {
    private String name;
    private int skillLevel;

    @Builder.Default
    private boolean onDuty =true;
}
