package com.hanu.CloudKitchen.Data;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Products {

    @Id
    private long id;
    private String name;
    private int price;
    private String description;
    private String image;
}
