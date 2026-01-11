package org.example.data.models;
<<<<<<< HEAD

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class Booking {
    @Id
    private String id;
    private Contract contract;
    private boolean isBooked;
    private LocalDate bookingDate = LocalDate.now();

=======
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;
import java.util.List;


@Data
@Document
public class Booking {
    @Id
    String id;
    private Contract contract;
    private boolean isBooked;
    private LocalDate bookingDate;
>>>>>>> 03a658ea1225573e486c4a6ec96ef21dc5c7bf49
}
