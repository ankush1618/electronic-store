package com.anku.electronic.store.entities;


import jakarta.persistence.*;
import lombok.*;

//Entity used for storing data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@Entity
@Table(name="users")
public class User {


    @Id
   // @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String userId;

    @Column(name="user_name")
    private String name;

    @Column(name="user_email", unique = true)
    private String email;

    @Column(name="user_password", length=12, nullable = true)
    private String password;
    private String gender;

    @Column(length=1000)
    private String about;

    @Column(name="user_image_name")
    private String image;

}
