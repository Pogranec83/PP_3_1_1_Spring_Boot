package com.example.pp_spring_boot.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotEmpty(message = "не может быть пустым")
    @Size(min = 2, max = 55, message = "не может быть меньше двух букв")
    @Column
    private String name;

    @NotEmpty(message = "не может быть пустым")
    @Size(min = 2, max = 55, message = "не может быть меньше 2 или больше 55 букв")
    @Column
    private String surname;

}
