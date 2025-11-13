package com.frank.musicPlayer.dto.vo;

import com.frank.musicPlayer.enumeration.UserStatusEnum;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class UserManagementVO implements Serializable {

    private Long userId;
    private String username;
    private String phone;
    private String email;
    private String userAvatar;
    private String introduction;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 0: Enabled, 1: Disabled
    private UserStatusEnum userStatus;
}
