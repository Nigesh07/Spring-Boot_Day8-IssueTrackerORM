
package com.day8.IssueTrackerORM.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.day8.IssueTrackerORM.domain.Project;

public interface ProjectRepository extends JpaRepository<Project,Long>{
    
}
