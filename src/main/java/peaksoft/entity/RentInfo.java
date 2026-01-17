package peaksoft.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Entity
@Table(name = "rent_infos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RentInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "rentInfo_gen")
    @SequenceGenerator(
            name = "rentInfo_gen",
            sequenceName = "rentInfo_seq",
            allocationSize = 1
    )
    Long id;
    LocalDate checkIn;
    LocalDate checkOut;

    @ManyToOne
    Owner owner;

    @ManyToOne
    House house;

    @ManyToOne
    Customer customer;

    @ManyToOne
    Agency agency;
}
