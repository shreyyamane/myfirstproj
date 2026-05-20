package com.engdigest.myfirstproj.repository;

import com.engdigest.myfirstproj.model.Asset;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AssetRepository extends MongoRepository<Asset,String> {
    long countByStatus(String status);
    long count();
}
