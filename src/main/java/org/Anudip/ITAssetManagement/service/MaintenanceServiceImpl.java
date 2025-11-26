package org.Anudip.ITAssetManagement.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.Anudip.ITAssetManagement.dto.MaintenanceDto;
import org.Anudip.ITAssetManagement.entity.Asset;
import org.Anudip.ITAssetManagement.entity.MaintenanceRecord;
import org.Anudip.ITAssetManagement.exception.ResourceNotFoundException;
import org.Anudip.ITAssetManagement.repository.AssetRepository;
import org.Anudip.ITAssetManagement.repository.MaintenanceRepository;
import org.springframework.stereotype.Service;

@Service
public class MaintenanceServiceImpl implements MaintenanceService  {
	  private final MaintenanceRepository maintenanceRepository;
	    private final AssetRepository assetRepository;

	    public MaintenanceServiceImpl(MaintenanceRepository maintenanceRepository, AssetRepository assetRepository) {
	        this.maintenanceRepository = maintenanceRepository;
	        this.assetRepository = assetRepository;
	    }

	    @Override
	    public MaintenanceDto createRecord(MaintenanceDto dto) {
	        Asset a = assetRepository.findById(dto.getAssetId()).orElseThrow(() -> new ResourceNotFoundException("Asset not found"));
	        MaintenanceRecord r = new MaintenanceRecord();
	        r.setAsset(a);
	        r.setMaintenanceDate(dto.getMaintenanceDate() != null ? dto.getMaintenanceDate() : LocalDate.now());
	        r.setDescription(dto.getDescription());
	        r.setCost(dto.getCost());
	        r.setPerformedBy(dto.getPerformedBy());
	        MaintenanceRecord saved = maintenanceRepository.save(r);
	        dto.setId(saved.getId());
	        a.setStatus("IN_MAINTENANCE");
	        assetRepository.save(a);
	        return dto;
	    }

	    @Override
	    public MaintenanceDto getRecord(Long id) {
	        MaintenanceRecord r = maintenanceRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Record not found"));
	        return toDto(r);
	    }

	    @Override
	    public List<MaintenanceDto> getAllRecords() {
	        return maintenanceRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
	    }

	    @Override
	    public void deleteRecord(Long id) {
	        if (!maintenanceRepository.existsById(id)) throw new ResourceNotFoundException("Record not found");
	        maintenanceRepository.deleteById(id);
	    }

	    private MaintenanceDto toDto(MaintenanceRecord r) {
	        MaintenanceDto dto = new MaintenanceDto();
	        dto.setId(r.getId());
	        dto.setAssetId(r.getAsset() != null ? r.getAsset().getId() : null);
	        dto.setMaintenanceDate(r.getMaintenanceDate());
	        dto.setDescription(r.getDescription());
	        dto.setCost(r.getCost());
	        dto.setPerformedBy(r.getPerformedBy());
	        return dto;
	    
		
	}
	

}
