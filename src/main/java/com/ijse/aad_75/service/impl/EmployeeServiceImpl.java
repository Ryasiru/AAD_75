package com.ijse.aad_75.service.impl;

import com.ijse.aad_75.dto.EmployeeDTO;
import com.ijse.aad_75.entity.Employee;
import com.ijse.aad_75.enumaration.EmployeeStatus;
import com.ijse.aad_75.repository.EmployeeRepository;
import com.ijse.aad_75.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void saveEmployee(EmployeeDTO employeeDTO) {
        log.info("Execute method saveEmployee()");

        try{
            Employee employee = new Employee();
            employee.setFirstName(employeeDTO.getFirstName());
            employee.setLastName(employeeDTO.getLastName());
            employee.setAddress(employeeDTO.getAddress());
            employee.setJoinedDate(employeeDTO.getJoinedDate());

            employeeRepository.save(employee);
            log.info("Employee saveed....");

        }catch (Exception e){
            log.error("Error in method saveEmployee() : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {

        try{
            log.info("Execute method getAllEmployees()");

            List<EmployeeDTO> responseList = new ArrayList<>();

            List<Employee> employeeList = employeeRepository.findAll();

            for (Employee employee: employeeList) {

                EmployeeDTO dto = new EmployeeDTO();
                dto.setEmployeeId(employee.getEmployeeId());
                dto.setFirstName(employee.getFirstName());
                dto.setLastName(employee.getLastName());

                responseList.add(dto);
            }

            log.info("returning response data...");
            return responseList;

        }catch (Exception e){
            log.error("Error in method getAllEmployees() : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public EmployeeDTO getEmployeeDetails(long employeeId) {
        log.info("Execute method getEmployeeDetails() id{}",employeeId);
        try{

            Optional<Employee> optionalEmployee = employeeRepository.findById(employeeId);

            if(optionalEmployee.isEmpty())
                throw new RuntimeException("Sorry, related employee is not found.");

            Employee employee = optionalEmployee.get();

            EmployeeDTO responseData = new EmployeeDTO();
            responseData.setEmployeeId(employee.getEmployeeId());
            responseData.setFirstName(employee.getFirstName());
            responseData.setLastName(employee.getLastName());

            return responseData;

        }catch (Exception e){
            log.error("Error in method getEmployeeDetails() : "+e.getMessage());
            throw e;
        }
    }

    @Override
    public void changeEmployeeStatus(long employeeId) {
        log.info("Execute method changeEmployeeStatus() id{}",employeeId);
        try{

            Optional<Employee> optionalEmployee = employeeRepository.findById(employeeId);
            if(optionalEmployee.isEmpty())
                throw new RuntimeException("Sorry, related employee is not found.");

            Employee employee = optionalEmployee.get();
            employee.setEmployeeStatus(EmployeeStatus.INACTIVE);

            employeeRepository.save(employee);

        }catch (Exception e){
            log.error("Error in method changeEmployeeStatus() : "+e.getMessage());
            throw e;
        }
    }
}
