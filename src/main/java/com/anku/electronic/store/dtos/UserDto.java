package com.anku.electronic.store.dtos;


import com.anku.electronic.store.validateCustom.ImageNameValid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;


//DTO Used for Data transfer
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {

    private String userId;

    @Size(min=2, max=15, message="Invalid Name Provided!!!")
    private String name;

    //@Email(message="Invalid Email Format!!!!")
    @Pattern(
            regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "Invalid email format"
    )
    @NotBlank(message="Email is required!!!!")
    private String email;

    @NotBlank(message="Password is required!!!!")
    private String password;

    @Size(min=4,max=6,message="Invalid Gender !!!!")
    private String gender;

    @NotBlank(message="Enter About yourself!!!!!!")
    private String about;


    @ImageNameValid
    private String image;


//    @Pattern
//    Custom Validator
}
