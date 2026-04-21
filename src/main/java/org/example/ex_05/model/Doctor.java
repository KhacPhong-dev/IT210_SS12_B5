package org.example.ex_05.model;

import lombok.*;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Data
public class Doctor {
    private String id;
    private String name;
    private String specialty;
    private int experience;
    private String phone;
    private String address;
    private String joinDate;
    private String avatar;
}

