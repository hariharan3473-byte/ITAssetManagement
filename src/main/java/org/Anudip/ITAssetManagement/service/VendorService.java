package org.Anudip.ITAssetManagement.service;

import java.util.List;

import org.Anudip.ITAssetManagement.dto.VendorDto;

public interface VendorService {
	VendorDto createVendor(VendorDto dto);
    VendorDto getVendor(Long id);
    List<VendorDto> getAllVendors();
    VendorDto updateVendor(Long id, VendorDto dto);
    void deleteVendor(Long id);
}


