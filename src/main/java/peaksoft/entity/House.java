package peaksoft.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import peaksoft.enums.HouseType;

import java.math.BigDecimal;
import java.util.List;

import static jakarta.persistence.CascadeType.ALL;
import static jakarta.persistence.CascadeType.REMOVE;

@Entity
@Table(name = "houses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class House {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "house_gen")
    @SequenceGenerator(
            name = "house_gen",
            sequenceName = "house_seq",
            allocationSize = 1
    )
    Long id;
    HouseType houseType;
    BigDecimal price;
    Double rating;
    String description;
    Integer room;
    Boolean furniture;

    @OneToOne(cascade = ALL)
    Address address;

    @OneToMany(mappedBy = "house")
    List<RentInfo> rentInfos;

    @ManyToOne
    Owner owner;

}
