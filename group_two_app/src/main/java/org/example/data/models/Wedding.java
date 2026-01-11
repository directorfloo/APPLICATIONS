package org.example.data.models;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@Data
@Document
public class Wedding {
    @Id
    private String id;
    private LocalDateTime date;
    private String name;
    private Budget weddingBudget;
    private List<Guest> guests;
<<<<<<< HEAD
//    private List<Vendor> vendors;
    private List<HashMap<Vendor, Status>> vendors;
=======
    private List<Vendor> vendors;
    private List<Proposal> proposals;
>>>>>>> 03a658ea1225573e486c4a6ec96ef21dc5c7bf49
    private Checklist taskchecklist;
    private String location;
    private List<Proposal> proposals;



}





