package com.day8.IssueTrackerORM.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.day8.IssueTrackerORM.domain.User;


public interface UserRepository extends JpaRepository<User, Long> {

}
