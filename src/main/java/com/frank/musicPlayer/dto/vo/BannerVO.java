package com.frank.musicPlayer.dto.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class BannerVO implements Serializable {

    private Long bannerId;
    private String bannerUrl;
}
