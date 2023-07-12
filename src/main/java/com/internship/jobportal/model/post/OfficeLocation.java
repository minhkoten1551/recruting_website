package com.internship.jobportal.model.post;

import jakarta.persistence.*;
import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;
import lombok.Setter;

@Entity
@Table(name = "office_location")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OfficeLocation implements Serializable {

    @Id
    @SequenceGenerator(
        name = "office_location_id_seq",
        sequenceName = "office_location_id_seq",
        allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "office_location_id_seq")
    private Long id;
    private String officeName;
    private String street;
    private String district;
    private String city;
    private String country;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OfficeLocation that)) {
            return false;
        }
        return Objects.equals(id, that.id) && Objects.equals(officeName, that.officeName)
            && Objects.equals(street, that.street) && Objects.equals(district, that.district)
            && Objects.equals(city, that.city) && Objects.equals(country, that.country);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, officeName, street, district, city, country);
    }

    @Override
    public String toString() {
        return "OfficeLocation{" +
            "id=" + id +
            ", officeName='" + officeName + '\'' +
            ", street='" + street + '\'' +
            ", district='" + district + '\'' +
            ", city='" + city + '\'' +
            ", country='" + country + '\'' +
            '}';
    }
}
