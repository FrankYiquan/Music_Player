package com.frank.musicPlayer.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.frank.musicPlayer.enumeration.UserStatusEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Entity
@Table(name = "tb_user")
public class User {

    /**
     * User ID (primary key)
     * DB column: id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;   // was userId (renamed to id for US style)

    /**
     * Username: 4–16 chars (letters, numbers, underscore, hyphen)
     */
    @NotBlank(message = "Username cannot be blank")
    @Pattern(
        regexp = "^[a-zA-Z0-9_-]{4,16}$",
        message = "Invalid username format"
    )
    @Column(name = "username", nullable = false)
    private String username;

    /**
     * Password: 8–18 chars, at least two types (letter/number/symbol)
     */
    @NotBlank(message = "Password cannot be blank")
    @Pattern(
        regexp = "^(?![0-9]+$)(?![a-zA-Z]+$)[0-9A-Za-z\\W]{8,18}$",
        message = "Invalid password format"
    )
    @Column(name = "password", nullable = false)
    private String password;

    /**
     * Phone: Chinese phone format (1xxxx format)
     */
    @Pattern(
        regexp = "^1[3456789]\\d{9}$",
        message = "Invalid phone number"
    )
    @Column(name = "phone")
    private String phone;

    /**
     * Email
     */
    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    @Column(name = "email", nullable = false)
    private String email;

    /**
     * Avatar URL (S3 later)
     */
    @Column(name = "user_avatar")
    private String userAvatar;

    /**
     * User introduction — up to 100 characters
     */
    @Pattern(
        regexp = "^.{0,100}$",
        message = "Introduction must be ≤ 100 characters"
    )
    @Column(name = "introduction", length = 200)
    private String introduction;

    /**
     * Account creation time
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "create_time")
    private LocalDateTime createTime;

    /**
     * Last update time
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "update_time")
    private LocalDateTime updateTime;

    /**
     * User status: ENABLE or DISABLE, stored as 0/1 in DB
     */
    @Convert(converter = com.frank.musicPlayer.converter.UserStatusConverter.class)
    @Column(name = "status")
    private UserStatusEnum status;
}
