package com.example.studentCRUD.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class studentResponseDTO {
    private long id;
    private String name;
    private String email;
    private String gender;
    private String department;
    private List<String> courses;
    private List<String> courses1;
    private String address;
    private String phoneNumber;

}
