package com.example.demo.service;

import com.example.demo.model.Vendor;
import com.example.demo.repository.VendorRepository;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VendorService {

    @Autowired
    private VendorRepository vendorRepository;

    public Vendor login(String vendorId, String vendorMobilenumber) {
        return vendorRepository.findByVendorIdAndVendorMobilenumber(vendorId, vendorMobilenumber);
    }

    public Vendor getVendorById(String vendorId) {
        Optional<Vendor> vendor = vendorRepository.findById(vendorId);
        return vendor.orElse(null);
    }
}
