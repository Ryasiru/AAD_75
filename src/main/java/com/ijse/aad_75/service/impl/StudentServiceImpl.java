package com.ijse.aad_75.service.impl;

import com.ijse.aad_75.dto.StudentDTO;
import com.ijse.aad_75.entity.Student;
import com.ijse.aad_75.repository.StudentRepository;
import com.ijse.aad_75.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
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
