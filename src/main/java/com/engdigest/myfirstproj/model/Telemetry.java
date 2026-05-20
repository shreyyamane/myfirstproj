//Telemetry = Automatically collecting data from a remote system and sending it somewhere for monitoring
package com.engdigest.myfirstproj.model;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "telemetry")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Telemetry {

    @Id
    private String id;

    private String assetId;
    private double temperature;
    private double rpm;
    private double velocity;
}