package com.example.thithu40pcungmoinguoi.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "danh_muc")
public class DanhMuc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "ten")
    private String ten;

    @Column(name = "cap_do")
    private Integer capDo;

    @Column(name = "he_so")
    private Float heSo;

}
