package org.example.data.models;
<<<<<<< HEAD

import lombok.Data;

=======
import lombok.Data;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
>>>>>>> 03a658ea1225573e486c4a6ec96ef21dc5c7bf49
import java.time.LocalDate;

@Data
public class Proposal {
<<<<<<< HEAD
=======
    @Id
>>>>>>> 03a658ea1225573e486c4a6ec96ef21dc5c7bf49
    private String id;
    private String description;
    private boolean status;
    private String vendorId;
    private String weddingId;
    private double charge;
<<<<<<< HEAD
    private LocalDate date = LocalDate.now();
}
=======
    private LocalDate date;
}

>>>>>>> 03a658ea1225573e486c4a6ec96ef21dc5c7bf49
