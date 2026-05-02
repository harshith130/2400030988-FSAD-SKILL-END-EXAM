package com.hospital.service;

import com.hospital.entity.Hospital;
import java.util.List;
import java.util.Map;

public interface HospitalService {

    Hospital createHospital(Hospital hospital);

    Hospital getHospitalById(Long id);

    List<Hospital> getAllHospitals();

    Hospital updateHospital(Long id, Hospital hospital);

    void deleteHospital(Long id);

    void softDeleteHospital(Long id);

    List<Hospital> getHospitalsByCity(String city);

    List<Hospital> getHospitalsByState(String state);

    List<Hospital> getHospitalsByType(String type);

    List<Hospital> getActiveHospitals();

    List<Hospital> searchByName(String name);

    List<Hospital> getHospitalsWithAvailableBeds();

    List<Hospital> getHospitalsBySpecialization(String specialization);

    Hospital updateBedAvailability(Long id, Integer availableBeds);

    List<Map<String, Object>> getHospitalCountPerCity();
}
