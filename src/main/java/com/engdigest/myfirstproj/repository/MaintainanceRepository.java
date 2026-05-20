package com.engdigest.myfirstproj.repository;

import com.engdigest.myfirstproj.model.MaintainanceLog;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MaintainanceRepository extends MongoRepository<MaintainanceLog,String> {

    List<MaintainanceLog> findByAssetId(String assetid);
}
