package com.engdigest.myfirstproj.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.web.bind.annotation.*;

import org.bson.Document;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/alerts")
public class AlertController {

    @Autowired
    private MongoTemplate mongoTemplate;

    @GetMapping("/active")
    public Map<String, Long> activeAlerts() {
        Aggregation agg = Aggregation.newAggregation(
                Aggregation.group("assetId")  // group by assetId to count unique assets
        );
        AggregationResults<Document> results = mongoTemplate.aggregate(agg, "alerts", Document.class);
        long count = results.getMappedResults().size();
        Map<String, Long> map = new HashMap<>();
     map.put("count", count);
        return map;
    }
}
