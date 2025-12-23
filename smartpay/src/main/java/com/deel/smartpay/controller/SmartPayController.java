package com.deel.smartpay.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.deel.smartpay.service.SemanticSearchService;
import com.deel.smartpay.service.UserMatchingService;

@RestController
@RequestMapping("/api")
public class SmartPayController {
	
	private final UserMatchingService matchService;
    private final SemanticSearchService semanticService;

    public SmartPayController(UserMatchingService m, SemanticSearchService s){
        this.matchService = m;
        this.semanticService = s;
    }

    // TASK-1
    @GetMapping("/match/{txnId}")
    public Map<String,Object> match(@PathVariable String txnId){
        List<Map<String,Object>> users = matchService.matchUsers(txnId);
        return Map.of(
            "users", users,
            "total_number_of_matches", users.size()
        );
    }
    
 // TASK-2
    @GetMapping("/semantic")
    public Map<String,Object> semantic(@RequestParam String text){
        return semanticService.search(text);
    }

}
