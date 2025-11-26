package org.Anudip.ITAssetManagement.repository;

import org.Anudip.ITAssetManagement.entity.MaintenanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceRepository extends JpaRepository<MaintenanceRecord, Long> {

}
