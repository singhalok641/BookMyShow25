package com.scaler.bookmyshow25.models;

import com.scaler.bookmyshow25.models.enums.Feature;
import com.scaler.bookmyshow25.models.enums.Language;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class Show extends BaseModel{
    private Movie movie;
    private Date startTime;
    private Date endTime;
    private Screen screen;

    private List<Feature> features;
    private Language language;
}
