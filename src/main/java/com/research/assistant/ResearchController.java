package com.research.assistant;


import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController //
@RequestMapping("/api/research") //mapping all the endpoints defined in this controller with this URL
@CrossOrigin(origins = "*") //access all endpoints in this controller from any frontend, * -> can be a domain name as well
@AllArgsConstructor //all arg constructor with all the fields defined

public class ResearchController {
    private final ResearchService researchService;

    @PostMapping("/process")
    public ResponseEntity<String> processContent(@RequestBody ResearchRequest request){
        String result = researchService.processContent(request);
        return ResponseEntity.ok(result);
    }
}
