package com.market.datacollector.globalmarket.repository;

import com.market.datacollector.globalmarket.entity.GlobalIndex;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface GlobalIndexRepository extends JpaRepository<GlobalIndex, Long> {

    Optional<GlobalIndex> findByIndexName(String indexName);
    @Query("SELECT g FROM GlobalIndex g WHERE g.indexName = :indexName order by createdDate desc limit 1" )
    Optional<GlobalIndex> findFirstByIndexName(@Param("indexName") String indexName);

    @Query("SELECT g FROM GlobalIndex g WHERE g.indexName = :indexName AND g.lastUpdatedTime >= :startTime ORDER BY g.lastUpdatedTime DESC")
    List<GlobalIndex> findRecentByIndexName(@Param("indexName") String indexName, @Param("startTime") LocalDateTime startTime);

    @Query("SELECT g FROM GlobalIndex g WHERE g.indexName = :indexName AND g.lastUpdatedTime <= :time ORDER BY g.lastUpdatedTime DESC")
    Optional<GlobalIndex> findFirstByIndexNameAndLastUpdatedTime(@Param("indexName") String indexName, @Param("time") LocalDateTime time);
}