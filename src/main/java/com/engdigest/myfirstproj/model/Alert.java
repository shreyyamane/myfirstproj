package com.engdigest.myfirstproj.model;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "alerts")
@NoArgsConstructor
@AllArgsConstructor
public class Alert
{
    @Id
    private String id;

    private String assetId;
    private String message;
    private String severity;

}
