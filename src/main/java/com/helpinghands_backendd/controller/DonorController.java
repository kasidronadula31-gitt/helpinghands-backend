package com.helpinghands_backendd.controller;

import com.helpinghands_backendd.entity.Donor;
import com.helpinghands_backendd.dto.DonorResponse;
import com.helpinghands_backendd.service.DonorService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/donors")
public class DonorController {

    @Autowired
    private DonorService donorService;

    @PostMapping("/add")
    public Donor add(@RequestBody Donor donor){
        return donorService.addDonor(donor);
    }

    @GetMapping("/nearby")
    public List<DonorResponse> search(
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam String blood,
            @RequestParam double range){

        return donorService.searchNearby(lat,lon,blood,range);
    }
}