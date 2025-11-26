package org.Anudip.ITAssetManagement.controller;

import java.util.List;

import org.Anudip.ITAssetManagement.dto.MaintenanceDto;
import org.Anudip.ITAssetManagement.service.MaintenanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/maintenance")
public class MaintenanceController {
	 private final MaintenanceService maintenanceService;
	    public MaintenanceController(MaintenanceService maintenanceService) { this.maintenanceService = maintenanceService; }

	    @PostMapping
	    public ResponseEntity<MaintenanceDto> create(@Valid @RequestBody MaintenanceDto dto) { return ResponseEntity.ok(maintenanceService.createRecord(dto)); }

	    @GetMapping("/{id}")
	    public ResponseEntity<MaintenanceDto> get(@PathVariable Long id) { return ResponseEntity.ok(maintenanceService.getRecord(id)); }

	    @GetMapping
	    public ResponseEntity<List<MaintenanceDto>> getAll() { return ResponseEntity.ok(maintenanceService.getAllRecords()); }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> delete(@PathVariable Long id) { maintenanceService.deleteRecord(id); return ResponseEntity.noContent().build(); }
	}

	


