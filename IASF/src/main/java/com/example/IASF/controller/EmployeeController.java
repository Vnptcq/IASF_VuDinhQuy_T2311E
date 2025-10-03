package com.example.IASF.controller;

import com.example.IASF.entity.Employee;
import com.example.IASF.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;


    @GetMapping("/trangthai/{status}")
    public List<Employee> getByTrangThai(@PathVariable String status) {
        return employeeService.getByTrangThai(status);
    }


    @GetMapping("/vitri/{viTri}")
    public List<Employee> getByViTri(@PathVariable String viTri) {
        return employeeService.getByViTri(viTri);
    }


    @GetMapping("/search")
    public List<Employee> searchByMaNV(@RequestParam("q") String q) {
        return employeeService.searchByMaNV(q);
    }


    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {
        return employeeService.getById(id);
    }


    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.createEmployee(employee);
    }


    @GetMapping("/tongchiphi")
    public double tongChiPhi() {
        return employeeService.tinhTongChiPhiNhanSuDangLamViec();
    }
}
