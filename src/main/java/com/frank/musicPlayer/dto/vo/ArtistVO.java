package com.frank.musicPlayer.dto.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class ArtistVO implements Serializable {

    private Long artistId;
    private String artistName;
    private String avatar;
}
