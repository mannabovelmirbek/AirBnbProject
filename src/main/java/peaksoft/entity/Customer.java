package peaksoft.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import peaksoft.enums.FamilyStatus;
import peaksoft.enums.Gender;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "customer_gen")
    @SequenceGenerator(
            name = "customer_gen",
            sequenceName = "customer_seq",
            allocationSize = 1
    )
    Long id;
    String firstName;
    String lastName;
    @Column(unique = true)
    String email;
    LocalDate dateOfBirth;
    Gender gender;
    String nationality;
    FamilyStatus familyStatus;

    @OneToMany(mappedBy = "customer")
    List<RentInfo> rentInfos;

}
