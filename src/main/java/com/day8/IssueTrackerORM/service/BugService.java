package com.day8.IssueTrackerORM.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import com.day8.IssueTrackerORM.domain.Bug;
import com.day8.IssueTrackerORM.repository.BugRepository;

@Service
public class BugService {
    @Autowired
    private BugRepository bugRepository;

    public List<Bug> getAllBugs(){
        return bugRepository.findAll();
    }
}
