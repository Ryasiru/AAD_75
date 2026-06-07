package com.ijse.aad_75.service.impl;

import com.ijse.aad_75.dto.DepartmentDTO;
import com.ijse.aad_75.dto.request.UpdateDepartmentDTO;
import com.ijse.aad_75.entity.Department;
import com.ijse.aad_75.repository.DepartmentRepository;
import com.ijse.aad_75.service.DepartmentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public void saveDepartment(DepartmentDTO departmentDTO) {

        Department department = new Department();
        department.setDepartmentName(departmentDTO.getDepartmentName());
        department.setDepartmentLocation(departmentDTO.getDepartmentLocation());

        departmentRepository.save(department);

    }

    @Override
    public List<DepartmentDTO> getAllDepartments() {

        List<DepartmentDTO> responseList=new ArrayList<>();

        List<Department> departmentList = departmentRepository.findAll();
        for(Department d : departmentList){
            DepartmentDTO dto = new DepartmentDTO(d.getDepartmentId(),d.getDepartmentName(),d.getDepartmentLocation());
            responseList.add(dto);
        }

        return responseList;
    }

    @Override
    public DepartmentDTO getDepartmentDetails(long departmentId) {
        log.info("Execute method getDepartmentDetails id{}",departmentId);
        try{

            Optional<Department> optionalDepartment = departmentRepository.findById(departmentId);

            if(optionalDepartment.isEmpty())
                throw new RuntimeException("Sorry, related department is not found.");

            Department department = optionalDepartment.get();

            DepartmentDTO responseData = new DepartmentDTO();
            responseData.setDepartmentId(department.getDepartmentId());
            responseData.setDepartmentName(department.getDepartmentName());
            responseData.setDepartmentLocation(department.getDepartmentLocation());

            return responseData;


        }catch (Exception e){
            log.error("Error in getDepartmentDetails : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public void updateDepartment(DepartmentDTO departmentDTO) {
        log.info("Execute method updateDepartment dto{}",departmentDTO);
        try{

            Optional<Department> optionalDepartment = departmentRepository.findById(departmentDTO.getDepartmentId());
            if(optionalDepartment.isEmpty())
                throw new RuntimeException("Sorry, related department is not found.");

            Department department = optionalDepartment.get();

            System.out.println(department.getDepartmentId());

            department.setDepartmentLocation(departmentDTO.getDepartmentLocation());
            department.setDepartmentName(departmentDTO.getDepartmentName());

            departmentRepository.save(department);


        }catch (Exception e){
            log.error("Error in updateDepartment : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public void updateLocation(UpdateDepartmentDTO updateDepartmentDTO) {
        log.info("Execute method updateLocation dto{}",updateDepartmentDTO);
        try{

            Optional<Department> optionalDepartment = departmentRepository.findById(updateDepartmentDTO.getDepartmentId());
            if(optionalDepartment.isEmpty())
                throw new RuntimeException("Sorry, related department is not found.");

            Department department = optionalDepartment.get();

            department.setDepartmentLocation(updateDepartmentDTO.getDepartmentLocation());

            departmentRepository.save(department);

        }catch (Exception e){
            log.error("Error in updateLocation : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public List<DepartmentDTO> filterDepartment(String departmentName, String departmentLocation) {
        log.info("Execute method filterDepartment filter{}",departmentName);
        try{

            List<DepartmentDTO> responseList = new ArrayList<>();

            List<Department> departmentList =
                    departmentRepository.filterDepartments(departmentName,departmentLocation);

            for(Department department : departmentList){

                DepartmentDTO dto = new DepartmentDTO(department.getDepartmentId(),
                        department.getDepartmentName(),department.getDepartmentLocation());

                responseList.add(dto);
            }

            return responseList;

        }catch (Exception e){
            log.error("Error in filterDepartment : "+e.getMessage());
            throw e;
        }
    }
}
