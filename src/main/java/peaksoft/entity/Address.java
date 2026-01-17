package peaksoft.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.boot.models.annotations.internal.ImmutableAnnotation;

import java.util.List;

@Entity
@Table(name = "addresses", uniqueConstraints = @UniqueConstraint(columnNames = "street"))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "address_gen")
    @SequenceGenerator(
            name = "address_gen",
            sequenceName = "address_seq",
            allocationSize = 1
    )
    Long id;
    String city;
    String region;
    String street;

    @OneToOne(mappedBy = "address")
    Agency agency;
    @OneToOne(mappedBy = "address")
    House house;
}
