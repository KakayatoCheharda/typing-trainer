package com.example.typingtrainer.repository;

import com.example.typingtrainer.entity.SessionStat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StatRepository extends JpaRepository<SessionStat, Long> {

    @Query(value = "SELECT * FROM sessions_stats s WHERE s.created_at >= CURRENT_DATE - :days", nativeQuery = true)
    List<SessionStat> findLastDays(@Param("days") Integer days);

    List<SessionStat> findByLanguage(String language);

    @Query("SELECT MAX(s.accuracy) FROM SessionStat s")
    Double findBestAccuracy();

    @Query("SELECT AVG(s.accuracy) FROM SessionStat s WHERE s.language = :language")
    Double findAverageAccuracyByLanguage(@Param("language") String language);
}