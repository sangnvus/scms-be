package com.fpt.scms.model.entity;

import lombok.Data;

import javax.persistence.*;

@Entity
@Data
public class EstimateLoc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String language;
    private int numberOfInputOutput;
    private int numberLocOutput;
    private double loc;
    @ManyToOne
    private Feature feature;
}
