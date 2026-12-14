package com.test.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeResponse {

    private Integer id;
    private String name;
    private Integer departmentId;
    private String departmentName;
    private String profileImagePath;
}

