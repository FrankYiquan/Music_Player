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
@Table(name = "tb_comment")
public class Comment {

    /**
     * Comment ID (primary key)
     * Maps to db column: id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;   // Renamed from commentId → id (US convention)

    /**
     * User ID
     * (Foreign key to tb_user)
     */
    @Column(name = "user_id")
    private Long userId;

    /**
     * Song ID
     * (Foreign key to tb_song)
     */
    @Column(name = "song_id")
    private Long songId;

    /**
     * Playlist ID
     * (Foreign key to tb_playlist)
     */
    @Column(name = "playlist_id")
    private Long playlistId;

    /**
     * Comment text content
     */
    @Column(name = "content", nullable = false, columnDefinition = "TEXT")
    private String content;

    /**
     * Comment creation time
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Column(name = "create_time")
    private LocalDateTime createTime;

    /**
     * Comment type: 0 = song comment, 1 = playlist comment
     */
    @Column(name = "type")
    private Integer type;

    /**
     * Like count
     */
    @Column(name = "like_count")
    private Long likeCount;
}
