package com.example.internetbankingdemoapi.repository;

import com.example.internetbankingdemoapi.entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<PermissionEntity, Long> {
    PermissionEntity findByName(String name); // optional helper
}
