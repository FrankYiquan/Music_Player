package com.frank.musicPlayer.repository;

import com.frank.musicPlayer.entity.Song;
import com.frank.musicPlayer.entity.Artist;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface SongRepository extends JpaRepository<Song, Long> {

    // 1. Search with filters (SongVO use-case)
    @Query("""
        SELECT s
        FROM Song s
        LEFT JOIN s.artist a
        WHERE (:songName IS NULL OR s.songName LIKE %:songName%)
          AND (:artistName IS NULL OR a.artistName LIKE %:artistName%)
          AND (:album IS NULL OR s.album LIKE %:album%)
        """)
    Page<Song> searchSongs(
            @Param("songName") String songName,
            @Param("artistName") String artistName,
            @Param("album") String album,
            Pageable pageable);

    // 2. Admin search with filters
    @Query("""
        SELECT s
        FROM Song s
        LEFT JOIN s.artist a
        WHERE (:artistId IS NULL OR a.artistId = :artistId)
          AND (:songName IS NULL OR s.songName LIKE %:songName%)
          AND (:album IS NULL OR s.album LIKE %:album%)
        ORDER BY s.releaseTime DESC
        """)
    Page<Song> searchSongsAdmin(
            @Param("artistId") Long artistId,
            @Param("songName") String songName,
            @Param("album") String album,
            Pageable pageable);

    // 3. Random songs
    @Query("SELECT s FROM Song s ORDER BY function('RANDOM')")
    List<Song> findRandomSongs(Pageable pageable);

    // 4. Favorite song IDs → get aggregated style IDs
    @Query("""
        SELECT DISTINCT s.style
        FROM Song s
        WHERE s.songId IN :ids
        """)
    List<String> findFavoriteStyles(@Param("ids") List<Long> ids);

    // 5. Get recommended songs by styles
    @Query("""
        SELECT s
        FROM Song s
        WHERE s.style IN :styles
          AND s.songId NOT IN :favorite
        """)
    List<Song> findRecommendedSongs(
            @Param("styles") List<String> styles,
            @Param("favorite") List<Long> favoriteSongIds,
            Pageable pageable);
}
