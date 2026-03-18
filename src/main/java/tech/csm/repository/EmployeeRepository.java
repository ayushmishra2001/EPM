package tech.csm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tech.csm.entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
    // Intentionally no custom methods at this stage
}
