package com.selim.employee.service;

import com.selim.employee.dto.APIResponseDto;
import com.selim.employee.dto.EmployeeDto;

public interface EmployeeService {
    APIResponseDto getEmployeeById(Long id);
}
