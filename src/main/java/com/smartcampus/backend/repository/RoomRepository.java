package com.smartcampus.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartcampus.backend.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {

}