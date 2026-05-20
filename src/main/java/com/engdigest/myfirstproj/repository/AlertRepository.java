package com.engdigest.myfirstproj.repository;

import com.engdigest.myfirstproj.model.Alert;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface AlertRepository extends MongoRepository<Alert,String> {
    List<Alert> findByAssetId(String assetId);
}
