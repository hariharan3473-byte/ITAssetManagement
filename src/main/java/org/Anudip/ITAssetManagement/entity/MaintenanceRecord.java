package org.Anudip.ITAssetManagement.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "maintenance_records")
public class MaintenanceRecord {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne
	    @JoinColumn(name = "asset_id")
	    private Asset asset;

	    private LocalDate maintenanceDate;
	    private String description;
	    private Double cost;
	    private String performedBy;

	    public MaintenanceRecord() {}

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }
	    public Asset getAsset() { return asset; }
	    public void setAsset(Asset asset) { this.asset = asset; }
	    public LocalDate getMaintenanceDate() { return maintenanceDate; }
	    public void setMaintenanceDate(LocalDate maintenanceDate) { this.maintenanceDate = maintenanceDate; }
	    public String getDescription() { return description; }
	    public void setDescription(String description) { this.description = description; }
	    public Double getCost() { return cost; }
	    public void setCost(Double cost) { this.cost = cost; }
	    public String getPerformedBy() { return performedBy; }
	    public void setPerformedBy(String performedBy) { this.performedBy = performedBy; }
	}

	


