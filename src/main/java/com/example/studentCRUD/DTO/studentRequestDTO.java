package com.example.studentCRUD.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class studentRequestDTO {
    private String name;
    private String email;
    private String gender;
    private String address;
    private String phoneNumber;
}
