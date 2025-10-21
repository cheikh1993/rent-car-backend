package com.example.rentcar.model.DTO;

import com.example.rentcar.model.RoleEntity;
import jakarta.persistence.Column;

public class UserDTO {

    private String email;

    private Long id;


    private String nom;

   
    private String phone;

   

    private String profilePic;
    private String address;

    private RoleEntity role;

    public UserDTO() {
    }

    public UserDTO(String email, Long id, String nom, String phone, String profilePic, String address, RoleEntity role) {
        this.email = email;
        this.id = id;
        this.nom = nom;
        this.phone = phone;
        this.profilePic = profilePic;
        this.address = address;
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getProfilePic() {
        return profilePic;
    }

    public void setProfilePic(String profilePic) {
        this.profilePic = profilePic;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public RoleEntity getRole() {
        return role;
    }

    public void setRole(RoleEntity role) {
        this.role = role;
    }
}
