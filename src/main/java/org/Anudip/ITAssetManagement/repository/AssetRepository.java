package org.Anudip.ITAssetManagement.repository;


import org.Anudip.ITAssetManagement.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface AssetRepository extends JpaRepository<Asset, Long> {
	 Optional<Asset> findByAssetTag(String assetTag);
	}


