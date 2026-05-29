package com.zimakuinvestments.zimaku.hr.controllers;

import com.zimakuinvestments.zimaku.hr.models.JobTitle;
import com.zimakuinvestments.zimaku.hr.services.JobTitleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class JobTitleController {
    @Autowired
    private JobTitleService jobTitleService;
    @GetMapping("/jobtitles")
    @ResponseBody
    public List<JobTitle> getAll(){
        return jobTitleService.getAll();
    }


}
