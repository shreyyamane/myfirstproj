package com.engdigest.myfirstproj.model;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "maintenance_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MaintainanceLog {
    @Id
    private String id;

    private String assetId;
    private String issue;
    private String resolution;
    private String engineerName;
}
