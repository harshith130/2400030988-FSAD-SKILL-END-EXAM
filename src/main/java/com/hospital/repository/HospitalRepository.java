package com.hospital.repository;

import com.hospital.entity.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface HospitalRepository extends JpaRepository<Hospital, Long> {

    // Find by city
    List<Hospital> findByCity(String city);

    // Find by state
    List<Hospital> findByState(String state);

    // Find by hospital type
    List<Hospital> findByHospitalType(String hospitalType);

    // Find only active hospitals
    List<Hospital> findByIsActive(Boolean isActive);

    // Find by email
    Optional<Hospital> findByEmail(String email);

    // Find hospitals with available beds
    List<Hospital> findByAvailableBedsGreaterThan(Integer beds);

    // Search by name (case-insensitive)
    List<Hospital> findByHospitalNameContainingIgnoreCase(String name);

    // Custom HQL query - find by city and active status
    @Query("SELECT h FROM Hospital h WHERE h.city = :city AND h.isActive = true")
    List<Hospital> findActiveHospitalsByCity(@Param("city") String city);

    // Custom HQL - find hospitals by specialization keyword
    @Query("SELECT h FROM Hospital h WHERE h.specializations LIKE %:spec% AND h.isActive = true")
    List<Hospital> findBySpecialization(@Param("spec") String specialization);

    // Native SQL query - count hospitals per city
    @Query(value = "SELECT city, COUNT(*) as total FROM hospitals GROUP BY city", nativeQuery = true)
    List<Object[]> countHospitalsPerCity();

    // Find hospitals with bed availability below threshold
    @Query("SELECT h FROM Hospital h WHERE h.availableBeds < :threshold AND h.isActive = true")
    List<Hospital> findHospitalsWithLowBedAvailability(@Param("threshold") Integer threshold);
}
