package com.online.ecom.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TagRepository extends JpaRepository<com.online.ecom.model.Tag, UUID> {
    boolean existsByName(String name);
}
