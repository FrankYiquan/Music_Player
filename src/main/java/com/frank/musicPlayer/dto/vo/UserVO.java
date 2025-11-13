package com.frank.musicPlayer.dto.vo;

import lombok.Data;
import java.io.Serializable;

@Data
public class UserVO implements Serializable {

    private Long userId;
    private String username;
    private String phone;
    private String email;
    private String userAvatar;
    private String introduction;
}
