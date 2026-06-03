package com.example.scheduling_system.repository;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.scheduling_system.model.Scheduling;

public interface SchedulingRepository extends JpaRepository<Scheduling, Long> {

        @Query("""
                        SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END
                        FROM Scheduling s
                        WHERE s.user = :user
                        AND s.status = com.example.scheduling_system.model.StatusScheduling.AGENDADO
                        AND(s.startDate < :end AND s.endDate > :start)
                        AND (:ignoreId is NULL OR s.id <> :ignoreId)
                        """)

        boolean existsConflict(@Param("user") String user,
                        @Param("start") LocalDateTime start,
                        @Param("end") LocalDateTime end,
                        @Param("ignoreId") Long ignoreId);
}
