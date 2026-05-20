package com.engdigest.myfirstproj.repository;

import com.engdigest.myfirstproj.model.Telemetry;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TelemetryRepository extends MongoRepository<Telemetry,String> {
    List<Telemetry> findByAssetId(String assetIdid);
    Telemetry findTopByAssetIdOrderByIdDesc(String assetId);


}
