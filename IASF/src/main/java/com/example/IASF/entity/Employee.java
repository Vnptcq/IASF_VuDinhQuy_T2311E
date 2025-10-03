package com.example.IASF.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.time.LocalDate;

@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ma_nv", nullable = false, unique = true)
    private String maNhanVien;

    private String hoTen;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate thoiGianOnboard;

    private String trangThai;

    private String viTriCongViec;

    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference
    private Salary salary;


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMaNhanVien() { return maNhanVien; }
    public void setMaNhanVien(String maNhanVien) { this.maNhanVien = maNhanVien; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public LocalDate getThoiGianOnboard() { return thoiGianOnboard; }
    public void setThoiGianOnboard(LocalDate thoiGianOnboard) { this.thoiGianOnboard = thoiGianOnboard; }

    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }

    public String getViTriCongViec() { return viTriCongViec; }
    public void setViTriCongViec(String viTriCongViec) { this.viTriCongViec = viTriCongViec; }

    public Salary getSalary() { return salary; }
    public void setSalary(Salary salary) {
        if (salary != null) {
            salary.setEmployee(this);
        }
        this.salary = salary;
    }
}
