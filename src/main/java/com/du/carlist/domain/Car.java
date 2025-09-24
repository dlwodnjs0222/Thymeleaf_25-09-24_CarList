package com.du.carlist.domain;

import lombok.Data;

@Data
public class Car {
    private Long id;
    private String carid;
    private String model;
    private String engin;
    private String color;
    private String maker;
    private int length;
    private int height;
}
