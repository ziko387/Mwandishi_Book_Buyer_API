package com.example.mwandishi_book_buyer.MODELS;

import com.example.mwandishi_book_buyer.Choice.Roles;
import com.example.mwandishi_book_buyer.GenerateRegistration.GenerateRegistration;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "Users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = false ,nullable = false)
    private String first_name;
    @Column(unique = false ,nullable = false)
    private String middle_name;
    @Column(unique = false ,nullable = false)
    private  String last_name;
    @Column(unique = true ,nullable = false)
    private String profile_picture;
    @Column(unique = true ,nullable = false)
    private String Reg_no;
    @Column(unique = false ,nullable = false)
    private  Roles  user_role;

    @PrePersist
    public void generateRegistrationNumber(){
        if (Reg_no == null || Reg_no.isBlank()){
            Reg_no = GenerateRegistration.generate(user_role);
        }
    }
}
