package com.intership.jobportal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Objects;

@Entity
@Table(name = "office_location")
@AllArgsConstructor
@NoArgsConstructor
public class OfficeLocation {
    @Id
    @SequenceGenerator(
            name = "office_location_id_seq",
            sequenceName = "office_location_id_seq",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "office_location_id_seq")
    private Long id;
    private String officeName;
    private String street;
    private String district;
    private String city;
    private String country;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOfficeName() {
        return officeName;
    }

    public void setOfficeName(String officeName) {
        this.officeName = officeName;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OfficeLocation that)) return false;
        return Objects.equals(id, that.id) && Objects.equals(officeName, that.officeName) && Objects.equals(street, that.street) && Objects.equals(district, that.district) && Objects.equals(city, that.city) && Objects.equals(country, that.country);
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
