package com.sadesign.interior_design.service;

import com.sadesign.interior_design.entity.Room;
import com.sadesign.interior_design.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;

    public Room saveRoom(Room room) {
        return roomRepository.save(room);
    }

    public Optional<Room> findById(Long id) {
        return roomRepository.findById(id);
    }

    public List<Room> findAllRooms() {
        return roomRepository.findAll();
    }

    public List<Room> findByProjectId(Long projectId) {
        return roomRepository.findByProjectId(projectId);
    }

    public List<Room> searchRooms(String keyword) {
        return roomRepository.findByNameContainingIgnoreCase(keyword);
    }

    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }
}