package com.engdigest.myfirstproj.services;
import com.engdigest.myfirstproj.model.Asset;
import com.engdigest.myfirstproj.repository.AssetRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssetServices {


    private  AssetRepository ar;

    public AssetServices(AssetRepository ar)
    {

        this.ar=ar;
    }



    public Asset createAsset(Asset asset)
    {

        return ar.save(asset);
    }
    public List<Asset> getAllAssests()
    {

        return ar.findAll();
    }

    public Optional<Asset> getAssetById(String aid)
    {

        return ar.findById(aid);
    }
    public void deleteAsset(String id) {

        ar.deleteById(id);
    }

}
