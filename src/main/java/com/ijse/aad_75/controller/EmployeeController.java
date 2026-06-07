package com.ijse.aad_75.controller;

import com.ijse.aad_75.constant.CommonResponse;
import com.ijse.aad_75.dto.EmployeeDTO;
import com.ijse.aad_75.service.EmployeeService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ijse.aad_75.constant.ResponseCode.OPERATION_SUCCESS;
import static com.ijse.aad_75.constant.ResponseMessage.SUCCESS_MESSAGE;

//@Controller
//@ResponseBody
@RestController
@RequestMapping(value = "v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public String saveEmployee(@RequestBody EmployeeDTO employeeDTO){
        employeeService.saveEmployee(employeeDTO);
        return "Employee Saved....";
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public List<EmployeeDTO> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @GetMapping(value = "/{employeeId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse getEmployeeDetails(@PathVariable long employeeId){

        EmployeeDTO employeeDetails = employeeService.getEmployeeDetails(employeeId);

        return new CommonResponse(OPERATION_SUCCESS,employeeDetails,
                SUCCESS_MESSAGE);
    }

    @DeleteMapping(value = "/{employeeId}",produces = MediaType.APPLICATION_JSON_VALUE)
    public CommonResponse chageEmployeeStatus(@PathVariable long employeeId){
        employeeService.changeEmployeeStatus(employeeId);
        return new CommonResponse(OPERATION_SUCCESS,SUCCESS_MESSAGE);
    }
}
