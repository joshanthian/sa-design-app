package com.sadesign.interior_design.controller;

import com.sadesign.interior_design.entity.Material;
import com.sadesign.interior_design.service.MaterialService;
import com.sadesign.interior_design.service.RoomService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/materials")
@RequiredArgsConstructor
public class MaterialController {

    private final MaterialService materialService;
    private final RoomService roomService;

    @GetMapping
    public String listMaterials(Model model,
                                @RequestParam(required = false) String keyword) {
        List<Material> materials;
        if (keyword != null && !keyword.isEmpty()) {
            materials = materialService.searchMaterials(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            materials = materialService.findAllMaterials();
        }
        model.addAttribute("materials", materials);
        return "materials/list";
    }

    @GetMapping("/new")
    public String newMaterialForm(Model model,
                                  @RequestParam(required = false) Long roomId) {
        Material material = new Material();
        model.addAttribute("material", material);
        model.addAttribute("rooms", roomService.findAllRooms());
        model.addAttribute("selectedRoomId", roomId);
        return "materials/form";
    }

    @PostMapping("/save")
    public String saveMaterial(@Valid @ModelAttribute Material material,
                               BindingResult result, Model model,
                               @RequestParam(required = false) Long roomId,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("rooms", roomService.findAllRooms());
            return "materials/form";
        }
        if (roomId != null) {
            roomService.findById(roomId).ifPresent(material::setRoom);
        }
        materialService.saveMaterial(material);
        redirectAttributes.addFlashAttribute("successMessage",
                "Material saved successfully!");
        return "redirect:/materials";
    }

    @GetMapping("/edit/{id}")
    public String editMaterial(@PathVariable Long id, Model model) {
        Material material = materialService.findById(id)
                .orElseThrow(() -> new RuntimeException("Material not found"));
        model.addAttribute("material", material);
        model.addAttribute("rooms", roomService.findAllRooms());
        return "materials/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteMaterial(@PathVariable Long id,
                                 RedirectAttributes redirectAttributes) {
        materialService.deleteMaterial(id);
        redirectAttributes.addFlashAttribute("successMessage",
                "Material deleted successfully!");
        return "redirect:/materials";
    }
}