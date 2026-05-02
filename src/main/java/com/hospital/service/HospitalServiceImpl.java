package com.hospital.service;

import com.hospital.entity.Hospital;
import com.hospital.exception.HospitalNotFoundException;
import com.hospital.repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class HospitalServiceImpl implements HospitalService {

    private final HospitalRepository hospitalRepository;

    @Autowired
    public HospitalServiceImpl(HospitalRepository hospitalRepository) {
        this.hospitalRepository = hospitalRepository;
    }

    // ─── CREATE ─────────────────────────────────────────────────────────────────

    @Override
    public Hospital createHospital(Hospital hospital) {
        return hospitalRepository.save(hospital);
    }

    // ─── READ ────────────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public Hospital getHospitalById(Long id) {
        return hospitalRepository.findById(id)
                .orElseThrow(() -> new HospitalNotFoundException("Hospital not found with ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Hospital> getAllHospitals() {
        return hospitalRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Hospital> getHospitalsByCity(String city) {
        return hospitalRepository.findActiveHospitalsByCity(city);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Hospital> getHospitalsByState(String state) {
        return hospitalRepository.findByState(state);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Hospital> getHospitalsByType(String type) {
        return hospitalRepository.findByHospitalType(type);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Hospital> getActiveHospitals() {
        return hospitalRepository.findByIsActive(true);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Hospital> searchByName(String name) {
        return hospitalRepository.findByHospitalNameContainingIgnoreCase(name);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Hospital> getHospitalsWithAvailableBeds() {
        return hospitalRepository.findByAvailableBedsGreaterThan(0);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Hospital> getHospitalsBySpecialization(String specialization) {
        return hospitalRepository.findBySpecialization(specialization);
    }

    // ─── UPDATE ──────────────────────────────────────────────────────────────────

    @Override
    public Hospital updateHospital(Long id, Hospital updatedHospital) {
        Hospital existing = getHospitalById(id);

        existing.setHospitalName(updatedHospital.getHospitalName());
        existing.setAddress(updatedHospital.getAddress());
        existing.setCity(updatedHospital.getCity());
        existing.setState(updatedHospital.getState());
        existing.setPinCode(updatedHospital.getPinCode());
        existing.setPhoneNumber(updatedHospital.getPhoneNumber());
        existing.setEmail(updatedHospital.getEmail());
        existing.setHospitalType(updatedHospital.getHospitalType());
        existing.setTotalBeds(updatedHospital.getTotalBeds());
        existing.setAvailableBeds(updatedHospital.getAvailableBeds());
        existing.setSpecializations(updatedHospital.getSpecializations());
        existing.setAccreditation(updatedHospital.getAccreditation());
        existing.setWebsite(updatedHospital.getWebsite());
        existing.setEstablishedYear(updatedHospital.getEstablishedYear());

        return hospitalRepository.save(existing);
    }

    @Override
    public Hospital updateBedAvailability(Long id, Integer availableBeds) {
        Hospital hospital = getHospitalById(id);
        if (availableBeds < 0 || availableBeds > hospital.getTotalBeds()) {
            throw new IllegalArgumentException(
                "Available beds must be between 0 and total beds (" + hospital.getTotalBeds() + ")");
        }
        hospital.setAvailableBeds(availableBeds);
        return hospitalRepository.save(hospital);
    }

    // ─── DELETE ──────────────────────────────────────────────────────────────────

    @Override
    public void deleteHospital(Long id) {
        Hospital hospital = getHospitalById(id);
        hospitalRepository.delete(hospital);
    }

    @Override
    public void softDeleteHospital(Long id) {
        Hospital hospital = getHospitalById(id);
        hospital.setIsActive(false);
        hospitalRepository.save(hospital);
    }

    // ─── ANALYTICS ───────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public List<Map<String, Object>> getHospitalCountPerCity() {
        List<Object[]> rawResults = hospitalRepository.countHospitalsPerCity();
        List<Map<String, Object>> result = new ArrayList<>();
        for (Object[] row : rawResults) {
            Map<String, Object> entry = new HashMap<>();
            entry.put("city", row[0]);
            entry.put("count", row[1]);
            result.add(entry);
        }
        return result;
    }
}
