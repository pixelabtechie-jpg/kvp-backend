package com.online.ecom.repository;

import com.online.ecom.model.HomePageSection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface HomePageSectionRepository extends JpaRepository<HomePageSection, UUID> {
    List<HomePageSection> findBySectionId(UUID sectionId);
}
