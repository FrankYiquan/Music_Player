package com.frank.musicPlayer.repository;

import com.frank.musicPlayer.entity.UserFavorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface UserFavoriteRepository extends JpaRepository<UserFavorite, Long> {

    // 1. Get user's favorite song IDs (type = 0)
    @Query("""
        SELECT uf.songId
        FROM UserFavorite uf
        WHERE uf.userId = :userId
          AND uf.type = 0
        ORDER BY uf.createTime DESC
        """)
    List<Long> findFavoriteSongIds(@Param("userId") Long userId);

    // 2. Get user's favorite playlist IDs (type = 1)
    @Query("""
        SELECT uf.playlistId
        FROM UserFavorite uf
        WHERE uf.userId = :userId
          AND uf.type = 1
        ORDER BY uf.createTime DESC
        """)
    List<Long> findFavoritePlaylistIds(@Param("userId") Long userId);

    // 3. Same as above but without order (for recommendation logic)
    @Query("""
        SELECT uf.songId
        FROM UserFavorite uf
        WHERE uf.userId = :userId
          AND uf.type = 0
        """)
    List<Long> getFavoriteSongIdsByUserId(@Param("userId") Long userId);

    @Query("""
        SELECT uf.playlistId
        FROM UserFavorite uf
        WHERE uf.userId = :userId
          AND uf.type = 1
        """)
    List<Long> getFavoritePlaylistIdsByUserId(@Param("userId") Long userId);

    // 4. Mapping styles → favorite item IDs
    @Query("""
        SELECT uf.id
        FROM UserFavorite uf
        WHERE uf.style IN :styles
        """)
    List<Long> getFavoriteIdsByStyle(@Param("styles") List<String> styles);
}
