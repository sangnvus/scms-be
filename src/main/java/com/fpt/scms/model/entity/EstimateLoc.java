package com.fpt.scms.model.entity;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
public class EstimateLoc {
    @Id
    private String language;
    private int numberOfLocInput;

}
