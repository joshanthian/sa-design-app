package com.sadesign.interior_design.repository;

import com.sadesign.interior_design.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByNameContainingIgnoreCase(String name);
    List<Project> findByClientId(Long clientId);
    List<Project> findByStatus(String status);
}