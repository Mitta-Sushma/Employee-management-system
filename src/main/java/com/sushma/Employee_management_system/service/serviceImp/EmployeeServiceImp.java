package com.sushma.Employee_management_system.service.serviceImp;

import com.sushma.Employee_management_system.dto.employee.EmployeeRequestDto;
import com.sushma.Employee_management_system.dto.employee.EmployeeResponseDto;
import com.sushma.Employee_management_system.entity.Department;
import com.sushma.Employee_management_system.entity.Employee;
import com.sushma.Employee_management_system.entity.User;
import com.sushma.Employee_management_system.exception.EmailAlreadyExistsException;
import com.sushma.Employee_management_system.exception.EmployeeAccessDeniedException;
import com.sushma.Employee_management_system.exception.ResourceNotFoundException;
import com.sushma.Employee_management_system.mapper.EmployeeMapper;
import com.sushma.Employee_management_system.repository.DepartmentRepository;
import com.sushma.Employee_management_system.repository.EmployeeRepository;
import com.sushma.Employee_management_system.repository.UserRepository;
import com.sushma.Employee_management_system.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeServiceImp implements EmployeeService{

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeMapper employeeMapper;
    private final UserRepository userRepository;

    @Override
    public EmployeeResponseDto createEmployee(EmployeeRequestDto requestDto) {
        if(employeeRepository.existsByEmail(requestDto.getEmail())){
            throw new EmailAlreadyExistsException("Email already exists") ;
        }
        Department department=departmentRepository.findById(requestDto.getDepartmentId()).orElseThrow(()->new ResourceNotFoundException("Department not found") );
        User user=userRepository.findById(requestDto.getUserId()).orElseThrow(()->new ResourceNotFoundException("User not found"));
        Employee employee=employeeMapper.toEntity(requestDto);
        employee.setDepartment(department);
        employee.setUser(user);
        if(requestDto.getManagerId()!=null){
            Employee manager=employeeRepository.findById(requestDto.getManagerId()).orElseThrow(()->new ResourceNotFoundException("Manager not found") );
            employee.setManager(manager);
        }
        Employee saveEmployee=employeeRepository.save(employee);
        EmployeeResponseDto responseDto=employeeMapper.toResponseDto(saveEmployee);
        return responseDto;
    }

    @Override
    public EmployeeResponseDto getEmployeeById(Long id){
        Employee employee=employeeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Employee Not found"));
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username= authentication.getName();
        User user=userRepository.findByUsername(username).orElseThrow(()->new ResourceNotFoundException("User not found"));
        String role=user.getRole().getRoleName();
        //Admin can access any employee
        if(role.equals("ADMIN")){
            return employeeMapper.toResponseDto(employee);
        }
        //Manager can access only their team member
        if(role.equals("MANAGER")){
            Employee manager=employeeRepository.findByUserId(user.getId()).orElseThrow(()->new ResourceNotFoundException("Manager employee record not found"));
            if(employee.getManager()==null || !employee.getManager().getId().equals(manager.getId())){
                throw new EmployeeAccessDeniedException("You are not allowed to access this employee");
            }
            return employeeMapper.toResponseDto(employee);
        }
        //Employee can access only their own record
        if(employee.getUser()==null || !employee.getUser().getId().equals(user.getId())){
            throw new EmployeeAccessDeniedException("You are not allowed to access this employee");
        }
        EmployeeResponseDto responseDto =employeeMapper.toResponseDto(employee);
        return responseDto;
    }

    @Override
    public List<EmployeeResponseDto> getAllEmployees() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        String role = user.getRole().getRoleName();
        List<Employee> employees;
        // ADMIN → all employees
        if (role.equals("ADMIN")) {
            employees = employeeRepository.findAll();
        }
        // MANAGER → only employees managed by this manager
        else if (role.equals("MANAGER")) {
            Employee manager = employeeRepository.findByUserId(user.getId()).orElseThrow(() -> new ResourceNotFoundException("Manager employee record not found"));
            employees = employeeRepository.findByManagerId(manager.getId());
        }
        // EMPLOYEE → only themselves
        else {
            Employee employee = employeeRepository.findByUserId(user.getId()).orElseThrow(() -> new ResourceNotFoundException("Employee record not found"));
            employees = List.of(employee);
        }
        return employees.stream().map(employee -> employeeMapper.toResponseDto(employee)).toList();
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Requested employee not found to delete"));
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
        String role = user.getRole().getRoleName();
        // ADMIN can delete anyone
        if (role.equals("ADMIN")) {
            employeeRepository.delete(employee);
            return;
        }
        // MANAGER can delete only their team members
        if (role.equals("MANAGER")) {
            Employee manager = employeeRepository.findByUserId(user.getId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Manager employee record not found"));
            if (employee.getManager() == null ||
                    !employee.getManager().getId().equals(manager.getId())) {
                throw new EmployeeAccessDeniedException(
                        "You are not allowed to delete this employee");
            }
            employeeRepository.delete(employee);
        }
    }

    @Override
    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found to update"));
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
        String role = user.getRole().getRoleName();
        // ADMIN can update anyone
        if (role.equals("ADMIN")) {
            // Admin is allowed
        }
        // MANAGER can update only their team
        else if (role.equals("MANAGER")) {
            Employee manager = employeeRepository.findByUserId(user.getId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException(
                                    "Manager employee record not found"));
            if (employee.getManager() == null || !employee.getManager().getId().equals(manager.getId())) {
                throw new EmployeeAccessDeniedException(
                        "You are not allowed to update this employee");
            }
        }
        // EMPLOYEE can update only themselves
        else {
            if (employee.getUser() == null ||
                    !employee.getUser().getId().equals(user.getId())) {
                throw new EmployeeAccessDeniedException(
                        "You are not allowed to update this employee");
            }
        }
        // Email uniqueness check
        if (!employee.getEmail().equals(employeeRequestDto.getEmail())
                && employeeRepository.existsByEmail(employeeRequestDto.getEmail())) {

            throw new EmailAlreadyExistsException(
                    "Email Already exists");
        }
        // Department
        Department department = departmentRepository
                .findById(employeeRequestDto.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));
        employee.setFirstName(employeeRequestDto.getFirstName());
        employee.setLastName(employeeRequestDto.getLastName());
        employee.setEmail(employeeRequestDto.getEmail());
        employee.setPhoneNumber(employeeRequestDto.getPhoneNumber());
        employee.setDepartment(department);
        // Update manager only when managerId is provided
        if (employeeRequestDto.getManagerId() != null) {
            if (employeeRequestDto.getManagerId().equals(id)) {throw new ResourceNotFoundException("Employee cannot be their own manager");
            }
            Employee manager = employeeRepository.findById(employeeRequestDto.getManagerId()).orElseThrow(() ->new ResourceNotFoundException("Manager not found"));
            employee.setManager(manager);
        }
        // If managerId is null, existing manager is kept
        Employee updated = employeeRepository.save(employee);
        return employeeMapper.toResponseDto(updated);
    }
}
