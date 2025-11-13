package com.frank.musicPlayer.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Entity
@Table(name = "tb_user_favorite")
public class UserFavorite {

    /**
     * Favorite ID (primary key)
     * DB column: id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;   // was userFavoriteId

    /**
     * User ID
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;

    /**
     * Favorite type: 0 = song, 1 = playlist
     */
    @Column(name = "type", nullable = false)
    private Integer type;

    /**
     * Favorited song ID (nullable unless type=0)
     */
    @Column(name = "song_id")
    private Long songId;

    /**
     * Favorited playlist ID (nullable unless type=1)
     */
    @Column(name = "playlist_id")
    private Long playlistId;

    /**
     * Favorite creation time
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "create_time")
    private LocalDateTime createTime;
}
