package com.jayadev.employee_management;

import com.jayadev.employee_management.model.Employee;
import com.jayadev.employee_management.repository.EmployeeRepository;
import com.jayadev.employee_management.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void shouldReturnAllEmployees() {
        List<Employee> list = List.of(new Employee(), new Employee());
        when(repository.findAll()).thenReturn(list);
        assertEquals(2, service.getAll().size());
    }

    @Test
    void shouldSaveEmployee() {
        Employee e = new Employee();
        e.setName("Jayadev");
        when(repository.save(e)).thenReturn(e);
        assertEquals("Jayadev", service.save(e).getName());
    }

    @Test
    void shouldReturnEmployeeById() {
        Employee e = new Employee();
        e.setId(1L);
        when(repository.findById(1L)).thenReturn(Optional.of(e));
        assertEquals(1L, service.getById(1L).getId());
    }

    @Test
    void shouldThrowExceptionWhenEmployeeNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.getById(99L));
    }

    @Test
    void shouldDeleteEmployee() {
        doNothing().when(repository).deleteById(1L);
        service.delete(1L);
        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void shouldUpdateEmployee() {
        Employee e = new Employee();
        e.setId(1L);
        e.setName("Updated");
        when(repository.save(e)).thenReturn(e);
        assertEquals("Updated", service.update(1L, e).getName());
    }

    @Test
    void shouldReturnEmptyListWhenNoEmployees() {
        when(repository.findAll()).thenReturn(List.of());
        assertEquals(0, service.getAll().size());
    }

    @Test
    void shouldSaveEmployeeWithDepartment() {
        Employee e = new Employee();
        e.setDepartment("Engineering");
        when(repository.save(e)).thenReturn(e);
        assertEquals("Engineering", service.save(e).getDepartment());
    }

    @Test
    void shouldSaveEmployeeWithSalary() {
        Employee e = new Employee();
        e.setSalary(50000.0);
        when(repository.save(e)).thenReturn(e);
        assertEquals(50000.0, service.save(e).getSalary());
    }

    @Test
    void shouldSaveEmployeeWithEmail() {
        Employee e = new Employee();
        e.setEmail("jayadev@gmail.com");
        when(repository.save(e)).thenReturn(e);
        assertEquals("jayadev@gmail.com", service.save(e).getEmail());
    }
}