package edu.example.service;

import edu.example.dto.EmployeeDto;
import edu.example.entity.Employee;
import edu.example.exception.ResourceNotFoundException;
import edu.example.mapper.EmployeeMapper;
import edu.example.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService{

    private EmployeeRepository employeeRepository;

    @Override
    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Employee creactEmployee = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(creactEmployee);
    }

    @Override
    public EmployeeDto getEmployeeById(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->new ResourceNotFoundException("Employee is not exists with given Id :"+ employeeId));
        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public List<EmployeeDto> getAllEmployee() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream().map((employee) -> EmployeeMapper.mapToEmployeeDto(employee)).collect(Collectors.toList());

    }

    @Override
    public List<EmployeeDto> getAllEmployees() {
        return List.of();
    }
}
