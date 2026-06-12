package com.ijse.aad_75.service.impl;

import com.ijse.aad_75.dto.StudentDTO;
import com.ijse.aad_75.entity.School;
import com.ijse.aad_75.entity.Student;
import com.ijse.aad_75.repository.SchoolRepository;
import com.ijse.aad_75.repository.StudentRepository;
import com.ijse.aad_75.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final SchoolRepository schoolRepository;

    public StudentServiceImpl(StudentRepository studentRepository, SchoolRepository schoolRepository) {
        this.studentRepository = studentRepository;
        this.schoolRepository = schoolRepository;
    }

    @Override
    public void saveStudent(StudentDTO studentDTO) {
        log.info("Execute method saveStudent() dto{}",studentDTO);
        try{

            if(studentDTO.getStudentFirstName()==null)
                throw new RuntimeException("Student First name is missing");

            Student student = new Student();
            student.setStudentFirstName(studentDTO.getStudentFirstName());
            student.setStudentLastName(studentDTO.getStudentLastName());
            student.setContact(studentDTO.getContact());

            Optional<School> optionalSchool = schoolRepository.findById(studentDTO.getSchoolId());
            if(optionalSchool.isEmpty())
                throw new RuntimeException("Sorry, related school is not found.");

            School school = optionalSchool.get();

            student.setSchool(school);
            studentRepository.save(student);

        }catch (Exception e){
            log.error("Error in method saveStudent : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        log.info("Execute method getAllStudents()");
        try{

            List<StudentDTO> responseList=new ArrayList<>();

            List<Student> studentList = studentRepository.findAll();

            for(Student student : studentList){

                StudentDTO dto = new StudentDTO(student.getStudentId(),
                        student.getStudentFirstName(),student.getStudentLastName(),
                        student.getContact());

                responseList.add(dto);

            }

            return responseList;

        }catch (Exception e){
            log.error("Error in method getAllStudents : "+e.getMessage());
            throw e;
        }
    }
}
