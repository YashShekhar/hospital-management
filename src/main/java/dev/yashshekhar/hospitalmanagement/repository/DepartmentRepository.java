package dev.yashshekhar.hospitalmanagement.repository;

import dev.yashshekhar.hospitalmanagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
