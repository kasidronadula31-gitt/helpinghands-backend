package com.helpinghands_backendd.service;

import com.helpinghands_backendd.entity.Donor;
import com.helpinghands_backendd.dto.DonorResponse;
import com.helpinghands_backendd.repository.DonorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class DonorService {

    @Autowired
    private DonorRepository donorRepository;

    // Add donor
    public Donor addDonor(Donor donor){
        return donorRepository.save(donor);
    }

    // Search nearby donors
    public List<DonorResponse> searchNearby(double lat, double lon, String blood, double range){

        // ✅ Input validation
        if(blood == null || blood.trim().isEmpty()){
            throw new RuntimeException("Blood group is required");
        }

        blood = blood.trim(); // remove spaces

        List<Donor> donors = donorRepository.findByBloodGroupIgnoreCase(blood);

        List<DonorResponse> result = new ArrayList<>();

        for(Donor d : donors){

            double distance = calculateDistance(
                    lat, lon,
                    d.getLatitude(),
                    d.getLongitude()
            );

            if(distance <= range){

                DonorResponse res = new DonorResponse();

                res.setName(d.getName());
                res.setBloodGroup(d.getBloodGroup());
                res.setPhone(d.getPhone());
                res.setEmail(d.getEmail());

                // ✅ Round to 2 decimal places
                double roundedDistance = Math.round(distance * 100.0) / 100.0;
                res.setDistance(roundedDistance);

                result.add(res);
            }
        }

        // ✅ Sort by nearest
        result.sort(Comparator.comparingDouble(DonorResponse::getDistance));

        return result;
    }

    // Haversine formula
    public double calculateDistance(double lat1, double lon1, double lat2, double lon2){

        double R = 6371;

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a =
                Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                        Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                                Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return R * c;
    }
}