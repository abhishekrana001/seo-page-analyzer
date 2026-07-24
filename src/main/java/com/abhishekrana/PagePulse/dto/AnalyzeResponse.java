package com.abhishekrana.PagePulse.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AnalyzeResponse {
    private int httpStatus;
    private long responseTime;
    private String pageTitle;
    private String metaDescription;
    private int h1Count;
    private int imagesWithoutAlt;
    private int wordCount;

}
