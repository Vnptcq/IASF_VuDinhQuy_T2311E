package com.example.IASF.repository;

import com.example.IASF.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByTrangThai(String trangThai);
    List<Employee> findByViTriCongViec(String viTriCongViec);
    List<Employee> findByMaNhanVienContaining(String maNhanVien);

    List<Employee> findByThoiGianOnboardAfter(LocalDate date);
    List<Employee> findByThoiGianOnboardBefore(LocalDate date);
}
