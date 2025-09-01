package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Room;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.RoomRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Service.RoomService;

@RestController
public class RoomController {

    @Autowired
    private RoomRepository roomRepository;

    @PostMapping("/room")
    public ResponseEntity<Room> submitRoom(@RequestBody Room room) {
        Room saved = roomRepository.save(room);
        return ResponseEntity.ok(saved);
    }

    @Autowired
    private RoomService roomService;

    @GetMapping("/room/{roomNum}")
    public ResponseEntity<Room> getRoomByRoomNum(@PathVariable int roomNum){
        Room room=roomService.getRoomByRoomNum(roomNum);
        return ResponseEntity.ok(room);
    }

}
