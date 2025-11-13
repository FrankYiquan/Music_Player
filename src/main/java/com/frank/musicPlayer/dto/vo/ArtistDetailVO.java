package com.frank.musicPlayer.dto.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Data
public class ArtistDetailVO implements Serializable {

    private Long artistId;
    private String artistName;
    private Integer gender;
    private String avatar;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate birth;

    private String area;
    private String introduction;

    // Songs under this artist
    private List<SongVO> songs;
}
