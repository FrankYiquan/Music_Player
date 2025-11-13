package com.frank.musicPlayer.dto.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class SongVO implements Serializable {

    private Long songId;
    private String songName;
    private String artistName;
    private String album;
    private String duration;
    private String coverUrl;
    private String audioUrl;

    // 0 = not liked, 1 = liked
    private Integer likeStatus;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate releaseTime;
}
