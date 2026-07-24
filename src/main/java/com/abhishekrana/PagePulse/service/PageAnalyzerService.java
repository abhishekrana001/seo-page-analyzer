package com.abhishekrana.PagePulse.service;

import com.abhishekrana.PagePulse.dto.AnalyzeRequest;
import com.abhishekrana.PagePulse.dto.AnalyzeResponse;

public interface PageAnalyzerService {
    AnalyzeResponse analyzepage(AnalyzeRequest request);
}
