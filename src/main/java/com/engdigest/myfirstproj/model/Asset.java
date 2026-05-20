package com.engdigest.myfirstproj.model;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "assests")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Asset {

    @Id
    private  String id;
    private String name;
    private String type;
    private String status;
}
