package com.sadesign.interior_design.controller;

import com.sadesign.interior_design.entity.Client;
import com.sadesign.interior_design.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @GetMapping
    public String listClients(Model model,
                              @RequestParam(required = false) String keyword) {
        List<Client> clients;
        if (keyword != null && !keyword.isEmpty()) {
            clients = clientService.searchClients(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            clients = clientService.findAllClients();
        }
        model.addAttribute("clients", clients);
        return "clients/list";
    }

    @GetMapping("/new")
    public String newClientForm(Model model) {
        model.addAttribute("client", new Client());
        return "clients/form";
    }

    @PostMapping("/save")
    public String saveClient(@Valid @ModelAttribute Client client,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "clients/form";
        }
        if (client.getId() != null) {
            clientService.findById(client.getId()).ifPresent(existing -> {
                client.setProjects(existing.getProjects());
            });
        }
        clientService.saveClient(client);
        redirectAttributes.addFlashAttribute("successMessage",
                "Client saved successfully!");
        return "redirect:/clients";
    }

    @GetMapping("/edit/{id}")
    public String editClient(@PathVariable Long id, Model model) {
        Client client = clientService.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        model.addAttribute("client", client);
        return "clients/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteClient(@PathVariable Long id,
                               RedirectAttributes redirectAttributes) {
        clientService.deleteClient(id);
        redirectAttributes.addFlashAttribute("successMessage",
                "Client deleted successfully!");
        return "redirect:/clients";
    }
}