package com.cts.productappreactive.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
public class Supplier {

    private int supplierId;
    private String name;
    private String location;
}
