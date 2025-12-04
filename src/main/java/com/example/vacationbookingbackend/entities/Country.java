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
@Table(name = "countries")
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "country_id")
    @JsonProperty("id") // Aligns with the DTO's 'id' field
    private Long id;

    @Column(name = "country", nullable = false)
    @JsonProperty("country_name") // Aligns with the DTO's 'country_name' field
    private String countryName;

    @Column(name = "create_date", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("create_date") // Optional, if you want to include these fields in JSON
    private Date createDate = new Date();

    @Column(name = "last_update", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    @JsonProperty("last_update") // Optional, if you want to include these fields in JSON
    private Date lastUpdate = new Date();

    @OneToMany(mappedBy = "country", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonProperty("divisions") // If you want divisions serialized in the JSON, otherwise, you can omit this.
    private Set<Division> divisions = new HashSet<>();

    @PreUpdate
    protected void onUpdate() {
        this.lastUpdate = new Date();
    }
}
