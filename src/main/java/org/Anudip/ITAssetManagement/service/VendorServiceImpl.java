package org.Anudip.ITAssetManagement.service;

import java.util.List;
import java.util.stream.Collectors;

import org.Anudip.ITAssetManagement.dto.VendorDto;
import org.Anudip.ITAssetManagement.entity.Vendor;
import org.Anudip.ITAssetManagement.exception.ResourceNotFoundException;
import org.Anudip.ITAssetManagement.repository.VendorRepository;
import org.springframework.stereotype.Service;

@Service
public class VendorServiceImpl implements VendorService {
	 private final VendorRepository vendorRepository;

	    public VendorServiceImpl(VendorRepository vendorRepository) { this.vendorRepository = vendorRepository; }

	    @Override
	    public VendorDto createVendor(VendorDto dto) {
	        Vendor v = new Vendor();
	        v.setName(dto.getName());
	        v.setContact(dto.getContact());
	        v.setEmail(dto.getEmail());
	        Vendor saved = vendorRepository.save(v);
	        dto.setId(saved.getId());
	        return dto;
	    }

	    @Override
	    public VendorDto getVendor(Long id) {
	        Vendor v = vendorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Vendor not found"));
	        return toDto(v);
	    }

	    @Override
	    public List<VendorDto> getAllVendors() {
	        return vendorRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
	    }

	    @Override
	    public VendorDto updateVendor(Long id, VendorDto dto) {
	        Vendor v = vendorRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Vendor not found"));
	        v.setName(dto.getName());
	        v.setContact(dto.getContact());
	        v.setEmail(dto.getEmail());
	        Vendor saved = vendorRepository.save(v);
	        return toDto(saved);
	    }

	    @Override
	    public void deleteVendor(Long id) {
	        if (!vendorRepository.existsById(id)) throw new ResourceNotFoundException("Vendor not found");
	        vendorRepository.deleteById(id);
	    }

	    private VendorDto toDto(Vendor v) {
	        VendorDto dto = new VendorDto();
	        dto.setId(v.getId());
	        dto.setName(v.getName());
	        dto.setContact(v.getContact());
	        dto.setEmail(v.getEmail());
	        return dto;
	    }
	}

	


