package com.selim.employee.service;

import com.selim.employee.dto.APIResponseDto;
import com.selim.employee.dto.EmployeeDto;
import com.selim.employee.dto.HotelDto;
import com.selim.employee.entities.Employee;
import com.selim.employee.repos.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    //private WebClient webClient;
    private APIClient apiClient;

    @Override
    public APIResponseDto getEmployeeById(Long id) {
        String dlocation;
        Employee employee = employeeRepository.findById(id).get();

        /*HotelDto hotelDto = webClient.get()
                .uri("http://localhost:8081/api/hotels/name/" +
                        employee.getHotName())
                .retrieve()
                .bodyToMono(HotelDto.class)
                .block();*/
        HotelDto hotelDto =apiClient.getHotByName(employee.getHotName());
        if (hotelDto == null) {
            dlocation = "Undefined";
        }
        else{
            dlocation=hotelDto.getHotLocation();
        }
        EmployeeDto employeeDto=new EmployeeDto(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getAge(),
                employee.getEmail(),
                employee.getHotName(),
                dlocation
        );

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setEmployeeDto(employeeDto);
        apiResponseDto.setHotelDto(hotelDto);
        return  apiResponseDto;
    }
}