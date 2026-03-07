package com.sadesign.interior_design.controller;

import com.sadesign.interior_design.entity.Project;
import com.sadesign.interior_design.service.ClientService;
import com.sadesign.interior_design.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;
    private final ClientService clientService;

    @GetMapping
    public String listProjects(Model model,
                               @RequestParam(required = false) String keyword) {
        List<Project> projects;
        if (keyword != null && !keyword.isEmpty()) {
            projects = projectService.searchProjects(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            projects = projectService.findAllProjects();
        }
        model.addAttribute("projects", projects);
        return "projects/list";
    }

    @GetMapping("/new")
    public String newProjectForm(Model model) {
        model.addAttribute("project", new Project());
        model.addAttribute("clients", clientService.findAllClients());
        return "projects/form";
    }

    @PostMapping("/save")
    public String saveProject(@Valid @ModelAttribute Project project,
                              BindingResult result, Model model,
                              @RequestParam(required = false) Long clientId,
                              RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("clients", clientService.findAllClients());
            return "projects/form";
        }
        if (clientId != null) {
            clientService.findById(clientId).ifPresent(project::setClient);
        }
        if (project.getId() != null) {
            projectService.findById(project.getId()).ifPresent(existing -> {
                project.setRooms(existing.getRooms());
            });
        }
        projectService.saveProject(project);
        redirectAttributes.addFlashAttribute("successMessage",
                "Project saved successfully!");
        return "redirect:/projects";
    }

    @GetMapping("/edit/{id}")
    public String editProject(@PathVariable Long id, Model model) {
        Project project = projectService.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        model.addAttribute("project", project);
        model.addAttribute("clients", clientService.findAllClients());
        return "projects/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteProject(@PathVariable Long id,
                                RedirectAttributes redirectAttributes) {
        projectService.deleteProject(id);
        redirectAttributes.addFlashAttribute("successMessage",
                "Project deleted successfully!");
        return "redirect:/projects";
    }

    @GetMapping("/{id}/rooms")
    public String viewProjectRooms(@PathVariable Long id, Model model) {
        Project project = projectService.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
        model.addAttribute("project", project);
        return "projects/rooms";
    }
}