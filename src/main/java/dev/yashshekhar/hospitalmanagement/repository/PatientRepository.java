package dev.yashshekhar.hospitalmanagement.repository;

import dev.yashshekhar.hospitalmanagement.dto.BloodGroupCountResponseDto;
import dev.yashshekhar.hospitalmanagement.entity.Patient;
import dev.yashshekhar.hospitalmanagement.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
    Optional<Patient> findByName(String aaravSharma);

    Patient findByBirthDate(LocalDate birthDate);

    @Query("SELECT p FROM Patient p WHERE p.bloodGroup = ?1")
    List<Patient> findByBloodGrout(@Param("bloodGroup") BloodGroupType bloodGroup);

    @Query("SELECT p.bloodGroup, COUNT(p) FROM Patient p GROUP BY p.bloodGroup")
    List<Object[]> countPatientByBloodGroup();

    @Modifying
    @Transactional
    @Query("UPDATE Patient p SET p.email = :email WHERE p.id = :id")
    int updateEmailById(@Param("email") String email, @Param("id") Long id);

    @Query("SELECT new dev.yashshekhar.hospitalmanagement.dto.BloodGroupCountResponseDto(p.bloodGroup, COUNT(p)) " +
            "FROM Patient p GROUP BY p.bloodGroup")
    List<BloodGroupCountResponseDto> countPatientByBloodGroupWithProjection();

    @Query(value = "select * from  hospitalmanagement.patient", nativeQuery = true)
    List<Patient> findAllPatients(Pageable pageable);
//    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments a LEFT JOIN FETCH a.doctor")
    @Query("SELECT p FROM Patient p LEFT JOIN FETCH p.appointments a")
    List<Patient> findAllPatientWithAppointments();
}
