package com.buffer.cric_api.model;

import lombok.Data;

@Data
public class PersonRequest {
    private String personId;
    private String firstName;
    private String lastName;
    private Integer age;
}
