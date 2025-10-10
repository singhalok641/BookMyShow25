package com.scaler.bookmyshow25.models;


import com.scaler.bookmyshow25.models.enums.Feature;
import com.scaler.bookmyshow25.models.enums.Language;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class Movie extends BaseModel{
    private String name;
    private Date releaseDate;

    @Enumerated(EnumType.ORDINAL)
    @ElementCollection
    private List<Feature> features;

    @Enumerated(EnumType.ORDINAL)
    @ElementCollection
    private List<Language> languages;
}
