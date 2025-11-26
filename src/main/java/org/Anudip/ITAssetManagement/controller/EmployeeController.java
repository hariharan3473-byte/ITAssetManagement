package org.Anudip.ITAssetManagement.controller;

import java.util.List;

import org.Anudip.ITAssetManagement.dto.EmployeeDto;
import org.Anudip.ITAssetManagement.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
	private final EmployeeService employeeService;
    public EmployeeController(EmployeeService employeeService) { this.employeeService = employeeService; }

    @PostMapping
    public ResponseEntity<EmployeeDto> create(@Valid @RequestBody EmployeeDto dto) { return ResponseEntity.ok(employeeService.createEmployee(dto)); }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> get(@PathVariable Long id) { return ResponseEntity.ok(employeeService.getEmployee(id)); }

    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAll() { return ResponseEntity.ok(employeeService.getAllEmployees()); }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> update(@PathVariable Long id, @Valid @RequestBody EmployeeDto dto) { return ResponseEntity.ok(employeeService.updateEmployee(id, dto)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { employeeService.deleteEmployee(id); return ResponseEntity.noContent().build(); }
}



