package com.frank.musicPlayer.converter;

import com.frank.musicPlayer.enumeration.UserStatusEnum;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class UserStatusConverter implements AttributeConverter<UserStatusEnum, Integer> {

    @Override
    public Integer convertToDatabaseColumn(UserStatusEnum attribute) {
        return attribute == null ? null : attribute.getId();
    }

    @Override
    public UserStatusEnum convertToEntityAttribute(Integer dbData) {
        return UserStatusEnum.fromId(dbData);
    }
}
