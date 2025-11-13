package com.frank.musicPlayer.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.HashSet;
import java.util.Set;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Entity
@Table(name = "tb_style")
public class Style {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;  // styleId renamed

    @Column(name = "name", nullable = false)
    private String name;

    /**
     * Reverse mapping of the many-to-many
     */
    @ManyToMany(mappedBy = "styles")
    private Set<Song> songs = new HashSet<>();
}
