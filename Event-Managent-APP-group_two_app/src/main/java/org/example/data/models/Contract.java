package org.example.data.models;

import lombok.Data;
<<<<<<< HEAD

import java.time.LocalDateTime;
@Data
public class Contract {
    private String id;
    private String vendorId;
    private String  weddingId;
    private String  proposalId;
    private LocalDateTime contractDate = LocalDateTime.now();
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String serviceDescription;
    private Policy paymentTerms;
    private Policy cancellationPolicy;
    private boolean status;
}
=======
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Document(collection = "contracts")
public class Contract {
    @Id
    private String id;
    private String vendorId;
    private String weddingId;
    private String proposalId;
    private LocalDateTime contractDate;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String serviceDescription;
    private Policy paymentPolicy;
    private Policy cancellationPolicy;
    private boolean status;
}
>>>>>>> 03a658ea1225573e486c4a6ec96ef21dc5c7bf49
