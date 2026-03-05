package com.sadesign.interior_design.repository;

import com.sadesign.interior_design.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findByProjectId(Long projectId);
    List<Room> findByNameContainingIgnoreCase(String name);
    List<Room> findByType(String type);
}