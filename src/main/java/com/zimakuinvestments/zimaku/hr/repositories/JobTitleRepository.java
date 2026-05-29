package com.zimakuinvestments.zimaku.hr.repositories;

import com.zimakuinvestments.zimaku.hr.models.JobTitle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobTitleRepository extends JpaRepository<JobTitle,Integer> {
}
