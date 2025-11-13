package com.frank.musicPlayer.dto.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class PlaylistDetailVO implements Serializable {

    private Long playlistId;
    private String title;
    private String coverUrl;
    private String introduction;

    private List<SongVO> songs;

    // 0 = not liked, 1 = liked
    private Integer likeStatus;

    private List<CommentVO> comments;
}
