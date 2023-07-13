package com.internship.jobportal.dto.post;

import java.io.Serializable;
import lombok.AllArgsConstructor;

import java.util.Objects;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OfficeLocationDto implements Serializable {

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
        if (!(o instanceof OfficeLocationDto that)) {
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
        return "OfficeLocationDto{" +
            "id=" + id +
            ", officeName='" + officeName + '\'' +
            ", street='" + street + '\'' +
            ", district='" + district + '\'' +
            ", city='" + city + '\'' +
            ", country='" + country + '\'' +
            '}';
    }
}
