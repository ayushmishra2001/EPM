package tech.csm.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import tech.csm.entity.EmployeeProjectEntity;
import tech.csm.entity.EmployeeProjectId;

public interface EmployeeProjectRepository
        extends JpaRepository<EmployeeProjectEntity, EmployeeProjectId> {

    List<EmployeeProjectEntity> findByEmployeeEmployeeId(Long employeeId);

    List<EmployeeProjectEntity> findByProjectProjectId(Long projectId);
}
