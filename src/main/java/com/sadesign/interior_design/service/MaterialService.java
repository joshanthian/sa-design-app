package com.sadesign.interior_design.service;

import com.sadesign.interior_design.entity.Material;
import com.sadesign.interior_design.repository.MaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MaterialService {

    private final MaterialRepository materialRepository;

    public Material saveMaterial(Material material) {
        return materialRepository.save(material);
    }

    public Optional<Material> findById(Long id) {
        return materialRepository.findById(id);
    }

    public List<Material> findAllMaterials() {
        return materialRepository.findAll();
    }

    public List<Material> findByRoomId(Long roomId) {
        return materialRepository.findByRoomId(roomId);
    }

    public List<Material> searchMaterials(String keyword) {
        return materialRepository.findByNameContainingIgnoreCase(keyword);
    }

    public List<Material> searchByCategory(String category) {
        return materialRepository.findByCategoryContainingIgnoreCase(category);
    }

    public List<Material> searchBySupplier(String supplier) {
        return materialRepository.findBySupplierContainingIgnoreCase(supplier);
    }

    public void deleteMaterial(Long id) {
        materialRepository.deleteById(id);
    }
}