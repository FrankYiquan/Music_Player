package com.frank.musicPlayer.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Entity
@Table(name = "tb_song")
public class Song {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;   // songId renamed

    @Column(name = "artist_id")
    private Long artistId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "album")
    private String album;

    @Column(name = "lyric", columnDefinition = "TEXT")
    private String lyric;

    @Column(name = "duration")
    private String duration;

    /**
     * Deprecated old string-style field — remove or leave temporarily
     * Only if your frontend still uses it.
     */
    // @Column(name = "style")
    // private String style;

    @Column(name = "cover_url")
    private String coverUrl;

    @Column(name = "audio_url")
    private String audioUrl;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "release_time")
    private LocalDate releaseTime;

    /**
     * Many-to-many with Style using tb_genre
     */
    @ManyToMany
    @JoinTable(
        name = "tb_genre",
        joinColumns = @JoinColumn(name = "song_id"),
        inverseJoinColumns = @JoinColumn(name = "style_id")
    )
    private Set<Style> styles = new HashSet<>();

    @ManyToMany(mappedBy = "songs")
    private Set<Playlist> playlists = new HashSet<>();

}
