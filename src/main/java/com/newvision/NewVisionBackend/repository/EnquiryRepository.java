package com.newvision.NewVisionBackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.newvision.NewVisionBackend.entity.Enquiry;

public interface EnquiryRepository extends JpaRepository<Enquiry, Long> {

}
