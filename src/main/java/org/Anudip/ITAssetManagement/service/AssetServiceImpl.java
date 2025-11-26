package org.Anudip.ITAssetManagement.service;

import org.Anudip.ITAssetManagement.dto.AssetDto;
import org.Anudip.ITAssetManagement.entity.Asset;
import org.Anudip.ITAssetManagement.entity.AssetType;
import org.Anudip.ITAssetManagement.entity.Assignment;
import org.Anudip.ITAssetManagement.entity.Employee;
import org.Anudip.ITAssetManagement.entity.Vendor;
import org.Anudip.ITAssetManagement.exception.ResourceNotFoundException;
import org.Anudip.ITAssetManagement.repository.AssetRepository;
import org.Anudip.ITAssetManagement.repository.AssetTypeRepository;
import org.Anudip.ITAssetManagement.repository.AssignmentRepository;
import org.Anudip.ITAssetManagement.repository.EmployeeRepository;
import org.Anudip.ITAssetManagement.repository.VendorRepository;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class AssetServiceImpl implements AssetService {
    private final AssetRepository assetRepository;
    private final AssetTypeRepository assetTypeRepository;
    private final VendorRepository vendorRepository;
    private final EmployeeRepository employeeRepository;
    private final AssignmentRepository assignmentRepository;

    public AssetServiceImpl(AssetRepository assetRepository,
                            AssetTypeRepository assetTypeRepository,
                            VendorRepository vendorRepository,
                            EmployeeRepository employeeRepository,
                            AssignmentRepository assignmentRepository) {
        this.assetRepository = assetRepository;
        this.assetTypeRepository = assetTypeRepository;
        this.vendorRepository = vendorRepository;
        this.employeeRepository = employeeRepository;
        this.assignmentRepository = assignmentRepository;
    }

    @Override
    public AssetDto createAsset(AssetDto dto) {
        Asset a = new Asset();
        a.setAssetTag(dto.getAssetTag());
        a.setSerialNumber(dto.getSerialNumber());
        a.setModel(dto.getModel());
        AssetType at = assetTypeRepository.findById(dto.getAssetTypeId()).orElseThrow(() -> new ResourceNotFoundException("AssetType not found"));
        a.setAssetType(at);
        if (dto.getVendorId() != null) {
            Vendor v = vendorRepository.findById(dto.getVendorId()).orElseThrow(() -> new ResourceNotFoundException("Vendor not found"));
            a.setVendor(v);
        }
        a.setPurchaseDate(dto.getPurchaseDate());
        a.setPurchaseCost(dto.getPurchaseCost());
        a.setStatus(dto.getStatus() != null ? dto.getStatus() : "AVAILABLE");
        Asset saved = assetRepository.save(a);
        dto.setId(saved.getId());
        return dto;
    }

    @Override
    public AssetDto getAsset(Long id) {
        Asset a = assetRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Asset not found"));
        return toDto(a);
    }

    @Override
    public List<AssetDto> getAllAssets() {
        return assetRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public AssetDto updateAsset(Long id, AssetDto dto) {
        Asset a = assetRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Asset not found"));
        a.setAssetTag(dto.getAssetTag());
        a.setSerialNumber(dto.getSerialNumber());
        a.setModel(dto.getModel());
        if (dto.getAssetTypeId() != null) {
            AssetType at = assetTypeRepository.findById(dto.getAssetTypeId()).orElseThrow(() -> new ResourceNotFoundException("AssetType not found"));
            a.setAssetType(at);
        }
        if (dto.getVendorId() != null) {
            Vendor v = vendorRepository.findById(dto.getVendorId()).orElseThrow(() -> new ResourceNotFoundException("Vendor not found"));
            a.setVendor(v);
        }
        a.setPurchaseDate(dto.getPurchaseDate());
        a.setPurchaseCost(dto.getPurchaseCost());
        a.setStatus(dto.getStatus());
        Asset saved = assetRepository.save(a);
        return toDto(saved);
    }

    @Override
    public void deleteAsset(Long id) {
        if (!assetRepository.existsById(id)) throw new ResourceNotFoundException("Asset not found");
        assetRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void assignAssetToEmployee(Long assetId, Long employeeId) {
        Asset a = assetRepository.findById(assetId).orElseThrow(() -> new ResourceNotFoundException("Asset not found"));
        Employee e = employeeRepository.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
        if ("ASSIGNED".equalsIgnoreCase(a.getStatus())) throw new IllegalStateException("Asset already assigned");
        Assignment asg = new Assignment();
        asg.setAsset(a);
        asg.setEmployee(e);
        asg.setAssignedDate(LocalDate.now());
        assignmentRepository.save(asg);
        a.setStatus("ASSIGNED");
        assetRepository.save(a);
    }

    @Override
    @Transactional
    public void returnAsset(Long assetId) {
        Asset a = assetRepository.findById(assetId).orElseThrow(() -> new ResourceNotFoundException("Asset not found"));
        Assignment assignment = assignmentRepository.findAll().stream()
                .filter(asg -> asg.getAsset().getId().equals(assetId) && asg.getReturnedDate() == null)
                .findFirst().orElseThrow(() -> new ResourceNotFoundException("Active assignment not found"));
        assignment.setReturnedDate(LocalDate.now());
        assignmentRepository.save(assignment);
        a.setStatus("AVAILABLE");
        assetRepository.save(a);
    }

    private AssetDto toDto(Asset a) {
        AssetDto dto = new AssetDto();
        dto.setId(a.getId());
        dto.setAssetTag(a.getAssetTag());
        dto.setSerialNumber(a.getSerialNumber());
        dto.setModel(a.getModel());
        if (a.getAssetType() != null) dto.setAssetTypeId(a.getAssetType().getId());
        if (a.getVendor() != null) dto.setVendorId(a.getVendor().getId());
        dto.setPurchaseDate(a.getPurchaseDate());
        dto.setPurchaseCost(a.getPurchaseCost());
        dto.setStatus(a.getStatus());
        return dto;
    }
}



