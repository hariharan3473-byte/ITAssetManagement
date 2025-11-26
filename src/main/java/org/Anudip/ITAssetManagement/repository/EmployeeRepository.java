package org.Anudip.ITAssetManagement.repository;

import org.Anudip.ITAssetManagement.dto.EmployeeDto;
import org.Anudip.ITAssetManagement.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	Employee save(EmployeeDto e);

}
