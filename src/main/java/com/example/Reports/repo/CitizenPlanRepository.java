package com.example.Reports.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.Reports.entity.CitizenPlan;

public interface CitizenPlanRepository extends JpaRepository<CitizenPlan, Integer> {

    @Query("select distinct p.planName from CitizenPlan p")
    List<String> getPlanNames();

    @Query("select distinct p.planStatus from CitizenPlan p")
    List<String> getPlanStatuses();

    @Query("""
        select p from CitizenPlan p
        where (:planName is null or :planName = '' or p.planName = :planName)
        and (:planStatus is null or :planStatus = '' or p.planStatus = :planStatus)
        and (:gender is null or :gender = '' or p.gender = :gender)
        and (:startDate is null or p.planStartDate >= :startDate)
        and (:endDate is null or p.planEndDate <= :endDate)
    """)
    
    List<CitizenPlan> search(
        @Param("planName") String planName,
        @Param("planStatus") String planStatus,
        @Param("gender") String gender,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
}
