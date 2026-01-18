package com.WebScrapping.WebScrapping.Controller;

import com.WebScrapping.WebScrapping.Service.ScrapeService;
import com.WebScrapping.WebScrapping.model.ScrapeResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class ScrapeController {

    @Autowired
    private ScrapeService scrapeService;

    @GetMapping("/api/scrape")
    public ScrapeResponse scrape(@RequestParam String url) throws IOException {
        return scrapeService.webScrape(url);
    }

}
