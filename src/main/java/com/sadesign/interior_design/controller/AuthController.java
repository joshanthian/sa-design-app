package com.sadesign.interior_design.controller;

import com.sadesign.interior_design.service.ClientService;
import com.sadesign.interior_design.service.MaterialService;
import com.sadesign.interior_design.service.ProjectService;
import com.sadesign.interior_design.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final ClientService clientService;
    private final ProjectService projectService;
    private final RoomService roomService;
    private final MaterialService materialService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalClients",
                clientService.findAllClients().size());
        model.addAttribute("totalProjects",
                projectService.findAllProjects().size());
        model.addAttribute("totalRooms",
                roomService.findAllRooms().size());
        model.addAttribute("totalMaterials",
                materialService.findAllMaterials().size());
        model.addAttribute("recentProjects",
                projectService.findAllProjects().stream().limit(5).toList());
        model.addAttribute("currentPage", "dashboard");
        return "dashboard";
    }
}