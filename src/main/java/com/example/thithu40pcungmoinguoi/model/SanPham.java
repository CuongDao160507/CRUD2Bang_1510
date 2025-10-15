package com.example.thithu40pcungmoinguoi.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "san_pham")
public class SanPham {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ten")
    private String ten;

    @Column(name = "gia")
    private Integer gia;

    @Column(name = "con_bao_hanh")
    private Boolean conBaoHanh;

    @ManyToOne
    @JoinColumn(name = "id_danh_muc")
    private DanhMuc danhMuc;

}
