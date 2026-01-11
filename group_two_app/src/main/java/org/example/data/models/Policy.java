package org.example.data.models;

import lombok.Data;
<<<<<<< HEAD

@Data
public class Policy {
    private String id;
    private String description;
}
=======
import org.springframework.data.annotation.Id;

@Data
public class Policy {
    @Id
    private String id;
    private String description;
}
>>>>>>> 03a658ea1225573e486c4a6ec96ef21dc5c7bf49
