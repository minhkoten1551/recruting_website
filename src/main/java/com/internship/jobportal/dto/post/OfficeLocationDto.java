package com.internship.jobportal.dto.post;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OfficeLocationDto implements Serializable {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @Size(max = 50, message = "Office name cannot exceed 50 characters")
    private String officeName;

    @Size(max = 50, message = "Street cannot exceed 50 characters")
    private String street;

    @Size(max = 50, message = "District cannot exceed 50 characters")
    private String district;

    @Size(max = 50, message = "City cannot exceed 50 characters")
    private String city;

    @Size(max = 50, message = "Country cannot exceed 50 characters")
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
