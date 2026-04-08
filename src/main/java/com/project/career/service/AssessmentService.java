package com.project.career.service;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AssessmentService {

    public String evaluate(List<String> answers) {
        int score = 0;

        for(String ans : answers) {
            if(ans.equals("A")) score++;
        }

        if(score > 3)
            return "Engineering";
        else
            return "Arts";
    }
}