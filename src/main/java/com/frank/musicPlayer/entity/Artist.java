package com.frank.musicPlayer.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Entity
@Table(name = "tb_artist")
public class Artist {

    /**
     * Artist ID (primary key)
     * Maps to column "id"
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;   // US-standard naming (instead of artistId)

    /**
     * Artist name
     * Maps to column "name"
     */
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    /**
     * Gender: 0 = male, 1 = female
     */
    @Column(name = "gender")
    private Integer gender;

    /**
     * Avatar image URL (stored in S3 later)
     */
    @Column(name = "avatar")
    private String avatar;

    /**
     * Artist birth date
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "birth")
    private LocalDate birth;

    /**
     * Artist region / location
     */
    @Column(name = "area")
    private String area;

    /**
     * Artist biography / introduction
     */
    @Column(name = "introduction", columnDefinition = "TEXT")
    private String introduction;
}
