package com.abhishekrana.PagePulse.controller;

import com.abhishekrana.PagePulse.dto.AnalyzeRequest;
import com.abhishekrana.PagePulse.dto.AnalyzeResponse;
import com.abhishekrana.PagePulse.service.PageAnalyzerService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/api")
public class PageAnalyzerController {
    private final PageAnalyzerService pageAnalyzerService;

    @PostMapping("/analyze")
    public AnalyzeResponse analyzepage(@Valid @RequestBody AnalyzeRequest request){
        return pageAnalyzerService.analyzepage(request);
    }

}
