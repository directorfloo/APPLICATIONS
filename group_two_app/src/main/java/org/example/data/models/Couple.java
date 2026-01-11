package org.example.data.models;


import lombok.Data;
import org.springframework.data.annotation.Id;


@Data
<<<<<<< HEAD
=======
@Document
>>>>>>> 03a658ea1225573e486c4a6ec96ef21dc5c7bf49
public class Couple {
    @Id
    private String id;
    private String name;
    private String email;
    private Wedding weddingPlan;
    private String password;
}
