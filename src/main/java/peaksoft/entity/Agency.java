package peaksoft.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

import static jakarta.persistence.CascadeType.*;

@Entity
@Table(name = "agencies")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Agency {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "agency_gen")
    @SequenceGenerator(
            name = "agency_gen",
            sequenceName = "agency_seq",
            allocationSize = 1
    )
    Long id;

    String name;

    @Column(length = 13, nullable = false)
    String phoneNumber;

    public Agency(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    @OneToOne(cascade = ALL)
    Address address;

    @ManyToMany
    List<Owner> owners;

    @OneToMany(mappedBy = "agency", cascade = REMOVE)
    List<RentInfo> rentInfos;
}
