package com.selim.employee.restControllers;

import com.selim.employee.dto.APIResponseDto;
import com.selim.employee.dto.EmployeeDto;
import com.selim.employee.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;
@RestController
@RequestMapping("/api/employees")
@AllArgsConstructor
public class EmployeeController {
    private EmployeeService employeeService;
    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getEmployeeById(@PathVariable("id")
                                                     Long id )
    {
        return new ResponseEntity<APIResponseDto>(
                employeeService.getEmployeeById(id), HttpStatus.OK);
    }
}