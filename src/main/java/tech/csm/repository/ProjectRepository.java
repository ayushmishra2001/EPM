package tech.csm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import tech.csm.entity.ProjectEntity;

public interface ProjectRepository extends JpaRepository<ProjectEntity, Long> {
    // No custom queries at this stage
}
