package com.example.vacationbookingbackend.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "divisions")
public class Division {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "division_id")
    @JsonProperty("id")  // Maps "id" in JSON to "divisionId" in the entity
    private Long divisionId;  // CamelCase for Java consistency

    @Column(name = "division", nullable = false)
    @JsonProperty("division_name")  // Maps "division_name" in JSON to "division" in the entity
    private String division;

    @Column(name = "create_date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("createDate")  // Optional if you need to include in the JSON response
    private Date createDate = new Date();

    @Column(name = "last_update", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("lastUpdate")  // Optional if you need to include in the JSON response
    private Date lastUpdate = new Date();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", nullable = false, insertable = false, updatable = false )
//    @JsonProperty("country_id")  // Maps "country_id" from the DTO to the Country reference in the entity
    private Country country;

//    @OneToMany(mappedBy = "division", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @OneToMany(mappedBy = "division", cascade = CascadeType.ALL)
    @JsonProperty("customers")  // If you want to include customers in the JSON response
    private Set<Customer> customers = new HashSet<>();

    @Column(name = "country_id")
    private long country_id;

    public void setCountry(Country country) {
        setCountry_id(country.getId());
        this.country = country;
    }

}
