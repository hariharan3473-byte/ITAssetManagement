package org.Anudip.ITAssetManagement.controller;

import java.util.List;

import org.Anudip.ITAssetManagement.dto.AssetDto;
import org.Anudip.ITAssetManagement.service.AssetService;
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
@RequestMapping("/api/assets")
public class AssetController {
	private final AssetService assetService;
    public AssetController(AssetService assetService) { this.assetService = assetService; }

    @PostMapping
    public ResponseEntity<AssetDto> create(@Valid @RequestBody AssetDto dto) { return ResponseEntity.ok(assetService.createAsset(dto)); }

    @GetMapping("/{id}")
    public ResponseEntity<AssetDto> get(@PathVariable Long id) { return ResponseEntity.ok(assetService.getAsset(id)); }

    @GetMapping
    public ResponseEntity<List<AssetDto>> getAll() { return ResponseEntity.ok(assetService.getAllAssets()); }

    @PutMapping("/{id}")
    public ResponseEntity<AssetDto> update(@PathVariable Long id, @Valid @RequestBody AssetDto dto) { return ResponseEntity.ok(assetService.updateAsset(id, dto)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { assetService.deleteAsset(id); return ResponseEntity.noContent().build(); }

    @PostMapping("/{assetId}/assign/{employeeId}")
    public ResponseEntity<Void> assign(@PathVariable Long assetId, @PathVariable Long employeeId) { assetService.assignAssetToEmployee(assetId, employeeId); return ResponseEntity.ok().build(); }

    @PostMapping("/{assetId}/return")
    public ResponseEntity<Void> returnAsset(@PathVariable Long assetId) { assetService.returnAsset(assetId); return ResponseEntity.ok().build(); }
}



