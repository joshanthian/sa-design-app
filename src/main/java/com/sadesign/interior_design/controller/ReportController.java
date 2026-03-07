package com.sadesign.interior_design.controller;

import com.sadesign.interior_design.entity.Material;
import com.sadesign.interior_design.entity.Project;
import com.sadesign.interior_design.service.ClientService;
import com.sadesign.interior_design.service.MaterialService;
import com.sadesign.interior_design.service.ProjectService;
import com.sadesign.interior_design.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ProjectService projectService;
    private final ClientService clientService;
    private final RoomService roomService;
    private final MaterialService materialService;

    @GetMapping
    public String reportsHome(Model model) {
        return "reports/index";
    }

    @GetMapping("/projects")
    public String projectReport(Model model,
                                @RequestParam(required = false) String keyword,
                                @RequestParam(required = false) String status) {
        List<Project> projects;
        if (keyword != null && !keyword.isEmpty()) {
            projects = projectService.searchProjects(keyword);
        } else if (status != null && !status.isEmpty()) {
            projects = projectService.findByStatus(status);
        } else {
            projects = projectService.findAllProjects();
        }
        model.addAttribute("projects", projects);
        model.addAttribute("keyword", keyword);
        model.addAttribute("status", status);
        model.addAttribute("reportTitle", "Project Status Report");
        model.addAttribute("reportDateTime", LocalDateTime.now());
        model.addAttribute("totalProjects", projects.size());
        return "reports/projects";
    }

    @GetMapping("/materials")
    public String materialReport(Model model,
                                 @RequestParam(required = false) String keyword) {
        List<Material> materials;
        if (keyword != null && !keyword.isEmpty()) {
            materials = materialService.searchMaterials(keyword);
        } else {
            materials = materialService.findAllMaterials();
        }
        model.addAttribute("materials", materials);
        model.addAttribute("keyword", keyword);
        model.addAttribute("reportTitle", "Materials Cost Report");
        model.addAttribute("reportDateTime", LocalDateTime.now());
        model.addAttribute("totalMaterials", materials.size());
        return "reports/materials";
    }
    @GetMapping("/project-cost")
    public String projectCostReport(Model model,
                                    @RequestParam(required = false) Long projectId) {
        model.addAttribute("projects", projectService.findAllProjects());
        model.addAttribute("reportTitle", "Project Cost Summary Report");
        model.addAttribute("reportDateTime", LocalDateTime.now());

        if (projectId != null) {
            Project project = projectService.findById(projectId)
                    .orElseThrow(() -> new RuntimeException("Project not found"));
            model.addAttribute("selectedProject", project);

            // Calculate total cost per room and grand total
            java.math.BigDecimal grandTotal = java.math.BigDecimal.ZERO;
            java.util.Map<Long, java.math.BigDecimal> roomTotals = new java.util.HashMap<>();

            if (project.getRooms() != null) {
                for (com.sadesign.interior_design.entity.Room room : project.getRooms()) {
                    java.math.BigDecimal roomTotal = java.math.BigDecimal.ZERO;
                    if (room.getMaterials() != null) {
                        for (com.sadesign.interior_design.entity.Material material : room.getMaterials()) {
                            if (material.getCost() != null && material.getQuantity() != null) {
                                java.math.BigDecimal itemTotal = material.getCost()
                                        .multiply(java.math.BigDecimal.valueOf(material.getQuantity()));
                                roomTotal = roomTotal.add(itemTotal);
                            }
                        }
                    }
                    roomTotals.put(room.getId(), roomTotal);
                    grandTotal = grandTotal.add(roomTotal);
                }
            }
            model.addAttribute("roomTotals", roomTotals);
            model.addAttribute("grandTotal", grandTotal);
        }

        return "reports/project-cost";
    }
}