package com.frank.musicPlayer.dto.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Data
public class CommentVO implements Serializable {

    private Long commentId;
    private String username;
    private String userAvatar;
    private String content;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate createTime;

    private Long likeCount;
}
