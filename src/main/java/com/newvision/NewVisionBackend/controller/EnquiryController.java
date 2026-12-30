
package com.newvision.NewVisionBackend.controller;

import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.newvision.NewVisionBackend.entity.Enquiry;
import com.newvision.NewVisionBackend.service.EnquiryService;

@RestController
@RequestMapping("/api/enquiries")

public class EnquiryController {

    private final EnquiryService enquiryService;

    public EnquiryController(EnquiryService enquiryService) {
        this.enquiryService = enquiryService;
    }

    // Submit enquiry
    @PostMapping
    public ResponseEntity<Enquiry> createEnquiry(
            @Valid @RequestBody Enquiry enquiry) {
        return ResponseEntity.ok(
                enquiryService.saveEnquiry(enquiry)
        );
    }

    // Get all enquiries
    @GetMapping
    public ResponseEntity<List<Enquiry>> getAllEnquiries() {
        return ResponseEntity.ok(
                enquiryService.getAllEnquiries()
        );
    }

    // Get enquiry by ID
    @GetMapping("/{id}")
    public ResponseEntity<Enquiry> getEnquiryById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                enquiryService.getEnquiryById(id)
        );
    }

    // Update enquiry status
    @PatchMapping("/{id}/status")
    public ResponseEntity<Enquiry> updateStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> request) {

        String status = request.get("status");

        if (status == null ||
                !List.of("PENDING", "CONTACTED", "COMPLETED", "CANCELLED")
                        .contains(status.toUpperCase())) {
            return ResponseEntity.badRequest().build();
        }

        Enquiry enquiry = enquiryService.updateStatus(
                id, status.toUpperCase()
        );

        return ResponseEntity.ok(enquiry);
    }

    // Delete enquiry
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEnquiry(
            @PathVariable Long id) {

        enquiryService.deleteEnquiry(id);

        return ResponseEntity.ok("Enquiry deleted successfully");
    }
}
