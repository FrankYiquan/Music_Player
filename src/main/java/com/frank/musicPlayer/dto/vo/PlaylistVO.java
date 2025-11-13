package  com.frank.musicPlayer.dto.vo;

import lombok.Data;

import java.io.Serializable;

@Data
public class PlaylistVO implements Serializable {   
    
    private Long playlistId;
    private String title;
    private String coverUrl;
}