package peaksoft.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import peaksoft.enums.Gender;

import java.time.LocalDate;
import java.util.List;

import static jakarta.persistence.CascadeType.REMOVE;

@Entity
@Table(name = "owners", uniqueConstraints = @UniqueConstraint(columnNames = "email"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "owner_gen")
    @SequenceGenerator(
            name = "owner_gen",
            sequenceName = "owner_seq",
            allocationSize = 1
    )
    Long id;
    String firstName;
    String lastName;
    String email;
    LocalDate dateOfBirth;
    Gender gender;

    @ManyToMany(mappedBy = "owners")
    List<Agency> agencies;

    @OneToMany(mappedBy = "owner", cascade = REMOVE)
    List<House> houses;

}
