
package com.newvision.NewVisionBackend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.newvision.NewVisionBackend.entity.Enquiry;
import com.newvision.NewVisionBackend.repository.EnquiryRepository;

@Service
public class EnquiryService {

    private final EnquiryRepository enquiryRepository;

    public EnquiryService(EnquiryRepository enquiryRepository) {
        this.enquiryRepository = enquiryRepository;
    }

    // Save customer enquiry
    public Enquiry saveEnquiry(Enquiry enquiry) {
        enquiry.setStatus("PENDING");
        return enquiryRepository.save(enquiry);
    }

    // Get all enquiries
    public List<Enquiry> getAllEnquiries() {
        return enquiryRepository.findAll();
    }

    // Get enquiry by ID
    public Enquiry getEnquiryById(Long id) {
        return enquiryRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Enquiry not found"));
    }

    // Update enquiry status
    public Enquiry updateStatus(Long id, String status) {
        Enquiry enquiry = getEnquiryById(id);
        enquiry.setStatus(status);
        return enquiryRepository.save(enquiry);
    }

    // Delete enquiry
    public void deleteEnquiry(Long id) {
        if (!enquiryRepository.existsById(id)) {
            throw new RuntimeException("Enquiry not found");
        }
        enquiryRepository.deleteById(id);
    }
}
