package com.sadesign.interior_design.controller;

import com.sadesign.interior_design.entity.Room;
import com.sadesign.interior_design.service.ProjectService;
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
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;
    private final ProjectService projectService;

    @GetMapping
    public String listRooms(Model model,
                            @RequestParam(required = false) String keyword) {
        List<Room> rooms;
        if (keyword != null && !keyword.isEmpty()) {
            rooms = roomService.searchRooms(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            rooms = roomService.findAllRooms();
        }
        model.addAttribute("rooms", rooms);
        return "rooms/list";
    }

    @GetMapping("/new")
    public String newRoomForm(Model model,
                              @RequestParam(required = false) Long projectId) {
        Room room = new Room();
        model.addAttribute("room", room);
        model.addAttribute("projects", projectService.findAllProjects());
        model.addAttribute("selectedProjectId", projectId);
        return "rooms/form";
    }

    @PostMapping("/save")
    public String saveRoom(@Valid @ModelAttribute Room room,
                           BindingResult result, Model model,
                           @RequestParam(required = false) Long projectId,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("projects", projectService.findAllProjects());
            return "rooms/form";
        }
        if (projectId != null) {
            projectService.findById(projectId).ifPresent(room::setProject);
        }
        // If editing, preserve existing materials relationship
        if (room.getId() != null) {
            roomService.findById(room.getId()).ifPresent(existing -> {
                room.setMaterials(existing.getMaterials());
            });
        }
        roomService.saveRoom(room);
        redirectAttributes.addFlashAttribute("successMessage",
                "Room saved successfully!");
        return "redirect:/rooms";
    }

    @GetMapping("/edit/{id}")
    public String editRoom(@PathVariable Long id, Model model) {
        Room room = roomService.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        model.addAttribute("room", room);
        model.addAttribute("projects", projectService.findAllProjects());
        return "rooms/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteRoom(@PathVariable Long id,
                             RedirectAttributes redirectAttributes) {
        roomService.deleteRoom(id);
        redirectAttributes.addFlashAttribute("successMessage",
                "Room deleted successfully!");
        return "redirect:/rooms";
    }
}