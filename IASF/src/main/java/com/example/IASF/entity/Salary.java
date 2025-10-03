package com.example.IASF.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "salary")
public class Salary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double luongCung;
    private double phuCap;
    private double thueTNCN;
    private double baoHiem;
    private double luongThucNhan;

    @OneToOne
    @JoinColumn(name = "employee_id", unique = true)
    @JsonBackReference   // tránh vòng lặp khi serialize
    private Employee employee;

    public void tinhLuong() {
        this.thueTNCN = this.luongCung * 0.1;
        this.baoHiem = 600000;
        this.luongThucNhan = this.luongCung + this.phuCap - this.thueTNCN - this.baoHiem;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public double getLuongCung() { return luongCung; }
    public void setLuongCung(double luongCung) { this.luongCung = luongCung; }

    public double getPhuCap() { return phuCap; }
    public void setPhuCap(double phuCap) { this.phuCap = phuCap; }

    public double getThueTNCN() { return thueTNCN; }
    public void setThueTNCN(double thueTNCN) { this.thueTNCN = thueTNCN; }

    public double getBaoHiem() { return baoHiem; }
    public void setBaoHiem(double baoHiem) { this.baoHiem = baoHiem; }

    public double getLuongThucNhan() { return luongThucNhan; }
    public void setLuongThucNhan(double luongThucNhan) { this.luongThucNhan = luongThucNhan; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
}
