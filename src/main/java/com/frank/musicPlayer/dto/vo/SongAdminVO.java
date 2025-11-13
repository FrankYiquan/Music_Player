package com.frank.musicPlayer.dto.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class SongAdminVO implements Serializable {

    private Long songId;
    private String artistName;
    private String songName;
    private String album;
    private String lyric;
    private String duration;
    private String style;
    private String coverUrl;
    private String audioUrl;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate releaseTime;
}
