package dev.yashshekhar.hospitalmanagement.repository;

import dev.yashshekhar.hospitalmanagement.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}
