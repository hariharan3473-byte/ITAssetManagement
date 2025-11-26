package org.Anudip.ITAssetManagement.controller;

import java.util.List;

import org.Anudip.ITAssetManagement.dto.VendorDto;
import org.Anudip.ITAssetManagement.service.VendorService;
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
@RequestMapping("/api/vendors")
public class VendorController {
	 private final VendorService vendorService;
	    public VendorController(VendorService vendorService) { this.vendorService = vendorService; }

	    @PostMapping
	    public ResponseEntity<VendorDto> create(@Valid @RequestBody VendorDto dto) { return ResponseEntity.ok(vendorService.createVendor(dto)); }

	    @GetMapping("/{id}")
	    public ResponseEntity<VendorDto> get(@PathVariable Long id) { return ResponseEntity.ok(vendorService.getVendor(id)); }

	    @GetMapping
	    public ResponseEntity<List<VendorDto>> getAll() { return ResponseEntity.ok(vendorService.getAllVendors()); }

	    @PutMapping("/{id}")
	    public ResponseEntity<VendorDto> update(@PathVariable Long id, @Valid @RequestBody VendorDto dto) { return ResponseEntity.ok(vendorService.updateVendor(id, dto)); }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> delete(@PathVariable Long id) { vendorService.deleteVendor(id); return ResponseEntity.noContent().build(); }
	}



