package com.frank.musicPlayer.entity;

import com.frank.musicPlayer.converter.BannerStatusConverter;
import com.frank.musicPlayer.enumeration.BannerStatusEnum;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Entity
@Table(name = "tb_banner")
public class Banner {

    /**
     * Banner ID (primary key)
     * Maps to db column: id
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;   // US naming (instead of bannerId)

    /**
     * Banner image URL
     * Maps to: banner_url
     */
    @Column(name = "banner_url", nullable = false)
    private String bannerUrl;

    /**
     * Banner status: 0 = enabled, 1 = disabled
     * Enum is safely stored as VARCHAR
     */
    @Convert(converter = BannerStatusConverter.class)
    @Column(name = "status")
    private BannerStatusEnum status;

}
