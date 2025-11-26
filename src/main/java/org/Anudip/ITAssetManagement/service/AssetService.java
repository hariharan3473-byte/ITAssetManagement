package org.Anudip.ITAssetManagement.service;

import java.util.List;

import org.Anudip.ITAssetManagement.dto.AssetDto;

public interface AssetService {
	AssetDto createAsset(AssetDto dto);
    AssetDto getAsset(Long id);
    List<AssetDto> getAllAssets();
    AssetDto updateAsset(Long id, AssetDto dto);
    void deleteAsset(Long id);
    void assignAssetToEmployee(Long assetId, Long employeeId);
    void returnAsset(Long assetId);
}


