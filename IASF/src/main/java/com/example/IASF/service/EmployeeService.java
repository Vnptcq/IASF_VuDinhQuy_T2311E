package com.example.IASF.service;

import com.example.IASF.entity.Employee;
import com.example.IASF.entity.Salary;
import com.example.IASF.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getByTrangThai(String trangThai) {
        return employeeRepository.findByTrangThai(trangThai);
    }

    public List<Employee> getByViTri(String viTri) {
        return employeeRepository.findByViTriCongViec(viTri);
    }

    public List<Employee> searchByMaNV(String keyword) {
        return employeeRepository.findByMaNhanVienContaining(keyword);
    }

    public Employee getById(Long id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public Employee createEmployee(Employee employee) {

        Salary s = employee.getSalary();
        if (s != null) {
            s.setEmployee(employee);
            s.tinhLuong();
        }
        return employeeRepository.save(employee);
    }

    public double tinhTongChiPhiNhanSuDangLamViec() {
        List<Employee> ds = employeeRepository.findByTrangThai("Đang làm việc");
        double tong = 0.0;
        for (Employee e : ds) {
            Salary s = e.getSalary();
            if (s != null) {

                tong += s.getLuongThucNhan() + 2 * s.getBaoHiem() + s.getPhuCap();
            }
        }
        return tong;
    }
}
