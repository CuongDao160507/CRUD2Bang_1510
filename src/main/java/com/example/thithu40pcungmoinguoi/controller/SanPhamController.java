package com.example.thithu40pcungmoinguoi.controller;

import com.example.thithu40pcungmoinguoi.model.DanhMuc;
import com.example.thithu40pcungmoinguoi.model.SanPham;
import com.example.thithu40pcungmoinguoi.service.DanhMucService;
import com.example.thithu40pcungmoinguoi.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/sanPham")
public class SanPhamController {
    @Autowired
    DanhMucService danhMucService;

    @Autowired
    SanPhamService sanPhamService;

    @ModelAttribute("listDanhMuc")
    public List<DanhMuc> getListDanhMuc() {
        return danhMucService.findAll();
    }

    @GetMapping("/display")
    public String display(Model model) {
        model.addAttribute("listSanPham", sanPhamService.findAll());
        model.addAttribute("sanPham", new SanPham());
        return "sanPham/display";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute("sanPham")SanPham sanPham){
        sanPhamService.save(sanPham);
        return "redirect:/sanPham/display";
    }

    @GetMapping("/viewUpdate/{id}")
    public String viewUpdate(Model model, @PathVariable Integer id) {
        model.addAttribute("sanPham", sanPhamService.findById(id).orElse(null));
        return "sanPham/viewUpdate";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Integer id, @ModelAttribute("sanPham")SanPham sanPham){
        sanPhamService.save(sanPham);
        return "redirect:/sanPham/display";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Integer id) {
        sanPhamService.deleteById(id);
        return "redirect:/sanPham/display";
    }


}
