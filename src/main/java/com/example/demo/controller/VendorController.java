package com.example.demo.controller;

import com.example.demo.dto.LoginResponse;
import com.example.demo.model.UserEntity;
import com.example.demo.model.Vendor;
import com.example.demo.service.UserService;
import com.example.demo.service.VendorService;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VendorController {

    @Autowired
    private VendorService vendorService;

    @Autowired
    private UserService userService;

    private static final String FAKE_TOKEN_PREFIX = "fake-token-";

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody Vendor vendor) {
        Vendor existingVendor = vendorService.login(vendor.getVendorId(), vendor.getVendorMobilenumber());
        if (existingVendor != null) {
            String token = FAKE_TOKEN_PREFIX + existingVendor.getVendorId();
            return ResponseEntity.ok(new LoginResponse(token, existingVendor.getVendorId()));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/create-operator")
    public ResponseEntity<UserEntity> createOperator(
        @RequestHeader("Authorization") String token,
        @RequestBody UserEntity operator
    ) {
        if (token == null || !token.startsWith(FAKE_TOKEN_PREFIX)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String vendorId = token.substring(FAKE_TOKEN_PREFIX.length());
        Vendor vendor = vendorService.getVendorById(vendorId);

        if (vendor == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        operator.setId(UUID.randomUUID().toString());
        operator.setVendor(vendor);
        UserEntity createdOperator = userService.createUser(operator);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdOperator);
    }
}
