package com.zimakuinvestments.zimaku.hr.services;

import com.zimakuinvestments.zimaku.hr.models.JobTitle;
import com.zimakuinvestments.zimaku.hr.repositories.JobTitleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobTitleService {
    @Autowired
    private JobTitleRepository jobTitleRepository;

    public List<JobTitle> getAll(){
        return jobTitleRepository.findAll();
    }


}
