package com.hospital.controller;

import com.hospital.entity.Hospital;
import com.hospital.service.HospitalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/hospitals")
@CrossOrigin(origins = "*")
public class HospitalController {

    private final HospitalService hospitalService;

    @Autowired
    public HospitalController(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    // ─── CREATE ─────────────────────────────────────────────────────────────────

    /**
     * POST /api/hospitals
     * Create a new hospital
     */
    @PostMapping
    public ResponseEntity<Hospital> createHospital(@Valid @RequestBody Hospital hospital) {
        Hospital created = hospitalService.createHospital(hospital);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // ─── READ ────────────────────────────────────────────────────────────────────

    /**
     * GET /api/hospitals
     * Get all hospitals
     */
    @GetMapping
    public ResponseEntity<List<Hospital>> getAllHospitals() {
        return ResponseEntity.ok(hospitalService.getAllHospitals());
    }

    /**
     * GET /api/hospitals/{id}
     * Get hospital by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Hospital> getHospitalById(@PathVariable Long id) {
        return ResponseEntity.ok(hospitalService.getHospitalById(id));
    }

    /**
     * GET /api/hospitals/active
     * Get all active hospitals
     */
    @GetMapping("/active")
    public ResponseEntity<List<Hospital>> getActiveHospitals() {
        return ResponseEntity.ok(hospitalService.getActiveHospitals());
    }

    /**
     * GET /api/hospitals/search?name=Apollo
     * Search hospitals by name
     */
    @GetMapping("/search")
    public ResponseEntity<List<Hospital>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(hospitalService.searchByName(name));
    }

    /**
     * GET /api/hospitals/city/{city}
     * Get hospitals by city
     */
    @GetMapping("/city/{city}")
    public ResponseEntity<List<Hospital>> getByCity(@PathVariable String city) {
        return ResponseEntity.ok(hospitalService.getHospitalsByCity(city));
    }

    /**
     * GET /api/hospitals/state/{state}
     * Get hospitals by state
     */
    @GetMapping("/state/{state}")
    public ResponseEntity<List<Hospital>> getByState(@PathVariable String state) {
        return ResponseEntity.ok(hospitalService.getHospitalsByState(state));
    }

    /**
     * GET /api/hospitals/type/{type}
     * Get hospitals by type (Private, Government, etc.)
     */
    @GetMapping("/type/{type}")
    public ResponseEntity<List<Hospital>> getByType(@PathVariable String type) {
        return ResponseEntity.ok(hospitalService.getHospitalsByType(type));
    }

    /**
     * GET /api/hospitals/available-beds
     * Get hospitals that have available beds
     */
    @GetMapping("/available-beds")
    public ResponseEntity<List<Hospital>> getWithAvailableBeds() {
        return ResponseEntity.ok(hospitalService.getHospitalsWithAvailableBeds());
    }

    /**
     * GET /api/hospitals/specialization/{spec}
     * Get hospitals by specialization
     */
    @GetMapping("/specialization/{spec}")
    public ResponseEntity<List<Hospital>> getBySpecialization(@PathVariable String spec) {
        return ResponseEntity.ok(hospitalService.getHospitalsBySpecialization(spec));
    }

    /**
     * GET /api/hospitals/stats/city-count
     * Get hospital count grouped by city
     */
    @GetMapping("/stats/city-count")
    public ResponseEntity<List<Map<String, Object>>> getCountByCity() {
        return ResponseEntity.ok(hospitalService.getHospitalCountPerCity());
    }

    // ─── UPDATE ──────────────────────────────────────────────────────────────────

    /**
     * PUT /api/hospitals/{id}
     * Full update of a hospital
     */
    @PutMapping("/{id}")
    public ResponseEntity<Hospital> updateHospital(@PathVariable Long id,
                                                   @Valid @RequestBody Hospital hospital) {
        return ResponseEntity.ok(hospitalService.updateHospital(id, hospital));
    }

    /**
     * PATCH /api/hospitals/{id}/beds?availableBeds=50
     * Update bed availability only
     */
    @PatchMapping("/{id}/beds")
    public ResponseEntity<Hospital> updateBeds(@PathVariable Long id,
                                               @RequestParam Integer availableBeds) {
        return ResponseEntity.ok(hospitalService.updateBedAvailability(id, availableBeds));
    }

    // ─── DELETE ──────────────────────────────────────────────────────────────────

    /**
     * DELETE /api/hospitals/{id}
     * Hard delete a hospital
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteHospital(@PathVariable Long id) {
        hospitalService.deleteHospital(id);
        return ResponseEntity.ok(Map.of("message", "Hospital deleted successfully with ID: " + id));
    }

    /**
     * PATCH /api/hospitals/{id}/deactivate
     * Soft delete (mark as inactive)
     */
    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Map<String, String>> deactivateHospital(@PathVariable Long id) {
        hospitalService.softDeleteHospital(id);
        return ResponseEntity.ok(Map.of("message", "Hospital deactivated successfully with ID: " + id));
    }
}
