package com.frank.musicPlayer.converter;

import com.frank.musicPlayer.enumeration.BannerStatusEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class BannerStatusConverter implements AttributeConverter<BannerStatusEnum, Integer> {

    @Override
    public Integer convertToDatabaseColumn(BannerStatusEnum attribute) {
        return attribute == null ? null : attribute.getId();
    }

    @Override
    public BannerStatusEnum convertToEntityAttribute(Integer dbData) {
        return BannerStatusEnum.fromId(dbData);
    }
}


