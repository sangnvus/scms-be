package com.fpt.scms.model.entity;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
public class EstimateLoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int estimateLocId;
    private String functionType;
    private String language;
    private int numberOfLocInput;
}
