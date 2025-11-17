package com.example.Vehicle.Registration.Portal.controller;


import com.example.Vehicle.Registration.Portal.entity.Owner;
import com.example.Vehicle.Registration.Portal.service.OwnerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/owners")
public class OwnerController {

    @Autowired
    private OwnerService ownerService;

    @PostMapping
    public Owner createOwner(@RequestBody Owner owner) {
        return ownerService.saveOwner(owner);
    }

    @GetMapping
    public List<Owner> getOwners() {
        return ownerService.getAllOwners();
    }
}

