package org.Anudip.ITAssetManagement.service;

import java.util.List;

import org.Anudip.ITAssetManagement.dto.MaintenanceDto;

public interface MaintenanceService {
	 MaintenanceDto createRecord(MaintenanceDto dto);
	    MaintenanceDto getRecord(Long id);
	    List<MaintenanceDto> getAllRecords();
	    void deleteRecord(Long id);
	}


