package com.sadesign.interior_design.repository;

import com.sadesign.interior_design.entity.Material;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {
    List<Material> findByRoomId(Long roomId);
    List<Material> findByNameContainingIgnoreCase(String name);
    List<Material> findByCategoryContainingIgnoreCase(String category);
    List<Material> findBySupplierContainingIgnoreCase(String supplier);
}