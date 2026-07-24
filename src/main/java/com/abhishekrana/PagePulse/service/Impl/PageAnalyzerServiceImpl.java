package com.abhishekrana.PagePulse.service.Impl;

import com.abhishekrana.PagePulse.dto.AnalyzeRequest;
import com.abhishekrana.PagePulse.dto.AnalyzeResponse;
import com.abhishekrana.PagePulse.exception.PageAnalysisException;
import com.abhishekrana.PagePulse.service.PageAnalyzerService;
import com.abhishekrana.PagePulse.util.UrlValidator;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

@Service
public class PageAnalyzerServiceImpl implements PageAnalyzerService {

    @Override
    public AnalyzeResponse analyzepage(AnalyzeRequest request) {
        try {
            if(!UrlValidator.isValid(request.getUrl())) {
                throw new PageAnalysisException("Please enter a valid URL..");
            }

            long startTime = System.currentTimeMillis();

            Connection.Response response = Jsoup.connect(request.getUrl())
                    .userAgent("Mozilla/5.0")
                    .timeout(10000)
                    .execute();

            long endTime = System.currentTimeMillis();

            Document document = response.parse();
            AnalyzeResponse result = new AnalyzeResponse();
            // HTTP Status
            result.setHttpStatus(response.statusCode());

            // Response Time
            result.setResponseTime(endTime - startTime);

            // Page Title
            result.setPageTitle(document.title());

            // Meta Description
            String metaDescription = document.select("meta[name=description]").attr("content");
            result.setMetaDescription(metaDescription);

            // H1 Count
            result.setH1Count(document.select("h1").size());

            // Images Without Alt
            int imagesWithoutAlt = document.select("img:not([alt]), img[alt='']").size();
            result.setImagesWithoutAlt(imagesWithoutAlt);

            // Word Count
            String text = document.body().text();
            int wordCount = text.trim().isEmpty() ? 0 : text.trim().split("\\s+").length;
            result.setWordCount(wordCount);

            return result;

        } catch (PageAnalysisException e) {
            throw e;
        } catch (Exception e) {
            throw new PageAnalysisException("Failed to analyze the URL: " + request.getUrl());
        }
    }
}