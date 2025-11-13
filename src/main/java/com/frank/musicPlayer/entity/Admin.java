package com.frank.musicPlayer.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Entity
@Table(name = "tb_admin")
public class Admin {

    /**
     * Administrator ID (primary key)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id") // matches your old MyBatis table column
    private Long id;      // use "id" for US naming convention

    /**
     * Admin username
     * Format: 4–16 chars (letters, numbers, underscore, hyphen)
     */
    @NotBlank(message = "Username cannot be blank")
    @Pattern(regexp = "^[a-zA-Z0-9_-]{4,16}$", message = "Invalid username format")
    @Column(name = "username", nullable = false, length = 50)
    private String username;

    /**
     * Admin password
     * Format: 8–18 chars, must include at least two types: number, letter, symbol
     */
    @NotBlank(message = "Password cannot be blank")
    @Pattern(regexp = "^(?![0-9]+$)(?![a-zA-Z]+$)[0-9A-Za-z\\W]{8,18}$",
             message = "Invalid password format")
    @Column(name = "password", nullable = false, length = 255)
    private String password;
}
