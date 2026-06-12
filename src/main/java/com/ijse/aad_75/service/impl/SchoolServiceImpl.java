package com.ijse.aad_75.service.impl;

import com.ijse.aad_75.dto.SchoolDTO;
import com.ijse.aad_75.entity.School;
import com.ijse.aad_75.repository.SchoolRepository;
import com.ijse.aad_75.service.SchoolService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class SchoolServiceImpl implements SchoolService {

    private final SchoolRepository schoolRepository;

    public SchoolServiceImpl(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    @Override
    public void saveSchool(SchoolDTO schoolDTO) {

        School school = new School();
        school.setSchoolName(schoolDTO.getSchoolName());
        school.setSchoolLocation(schoolDTO.getSchoolLocation());

        schoolRepository.save(school);
    }
}
