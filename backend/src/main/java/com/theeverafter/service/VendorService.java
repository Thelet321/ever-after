package com.theeverafter.service;

import com.theeverafter.model.Vendor;
import com.theeverafter.repository.VendorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendorService {

    private final VendorRepository vendorRepository;

    public VendorService(VendorRepository vendorRepository) {
        this.vendorRepository = vendorRepository;
    }

    public Vendor createVendor(Vendor vendor) {
        return vendorRepository.save(vendor);
    }

    public Vendor getVendorById(Long id) {
        return vendorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + id));
    }

    public List<Vendor> getAllVendors() {
        return vendorRepository.findAll();
    }

    public Vendor updateVendor(Long id, Vendor updatedVendor) {
        Vendor existingVendor = getVendorById(id);
        if (updatedVendor.getEvent() != null) {
            existingVendor.setEvent(updatedVendor.getEvent());
        }
        if (updatedVendor.getCategory() != null) {
            existingVendor.setCategory(updatedVendor.getCategory());
        }
        if (updatedVendor.getName() != null) {
            existingVendor.setName(updatedVendor.getName());
        }
        if (updatedVendor.getPhone() != null) {
            existingVendor.setPhone(updatedVendor.getPhone());
        }
        if (updatedVendor.getStatus() != null) {
            existingVendor.setStatus(updatedVendor.getStatus());
        }
        if (updatedVendor.getPrice() != null) {
            existingVendor.setPrice(updatedVendor.getPrice());
        }
        return vendorRepository.save(existingVendor);
    }

    public void deleteVendor(Long id) {
        vendorRepository.deleteById(id);
    }
}
