package com.hospital;

import com.hospital.entity.Hospital;
import com.hospital.exception.HospitalNotFoundException;
import com.hospital.repository.HospitalRepository;
import com.hospital.service.HospitalService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

@SpringBootTest
@Transactional
class HospitalManagementApplicationTests {

    @Autowired
    private HospitalService hospitalService;

    @Autowired
    private HospitalRepository hospitalRepository;

    private Hospital sampleHospital;

    @BeforeEach
    void setUp() {
        sampleHospital = Hospital.builder()
                .hospitalName("Test Hospital")
                .address("123 Test Street")
                .city("TestCity")
                .state("TestState")
                .pinCode("500001")
                .phoneNumber("9876543210")
                .email("test@hospital.com")
                .hospitalType("Private")
                .totalBeds(100)
                .availableBeds(30)
                .specializations("Cardiology,Neurology")
                .isActive(true)
                .build();
    }

    @Test
    void contextLoads() {
        assertThat(hospitalService).isNotNull();
    }

    @Test
    void testCreateHospital() {
        Hospital saved = hospitalService.createHospital(sampleHospital);
        assertThat(saved.getHospitalId()).isNotNull();
        assertThat(saved.getHospitalName()).isEqualTo("Test Hospital");
    }

    @Test
    void testGetHospitalById() {
        Hospital saved = hospitalService.createHospital(sampleHospital);
        Hospital found = hospitalService.getHospitalById(saved.getHospitalId());
        assertThat(found.getHospitalName()).isEqualTo("Test Hospital");
    }

    @Test
    void testUpdateHospital() {
        Hospital saved = hospitalService.createHospital(sampleHospital);
        saved.setHospitalName("Updated Hospital");
        saved.setAvailableBeds(50);
        Hospital updated = hospitalService.updateHospital(saved.getHospitalId(), saved);
        assertThat(updated.getHospitalName()).isEqualTo("Updated Hospital");
        assertThat(updated.getAvailableBeds()).isEqualTo(50);
    }

    @Test
    void testDeleteHospital() {
        Hospital saved = hospitalService.createHospital(sampleHospital);
        Long id = saved.getHospitalId();
        hospitalService.deleteHospital(id);
        assertThatThrownBy(() -> hospitalService.getHospitalById(id))
                .isInstanceOf(HospitalNotFoundException.class);
    }

    @Test
    void testSoftDelete() {
        Hospital saved = hospitalService.createHospital(sampleHospital);
        hospitalService.softDeleteHospital(saved.getHospitalId());
        Hospital found = hospitalService.getHospitalById(saved.getHospitalId());
        assertThat(found.getIsActive()).isFalse();
    }

    @Test
    void testSearchByName() {
        hospitalService.createHospital(sampleHospital);
        List<Hospital> results = hospitalService.searchByName("Test");
        assertThat(results).isNotEmpty();
    }

    @Test
    void testUpdateBedAvailability() {
        Hospital saved = hospitalService.createHospital(sampleHospital);
        Hospital updated = hospitalService.updateBedAvailability(saved.getHospitalId(), 25);
        assertThat(updated.getAvailableBeds()).isEqualTo(25);
    }

    @Test
    void testInvalidBedAvailabilityThrowsException() {
        Hospital saved = hospitalService.createHospital(sampleHospital);
        assertThatThrownBy(() -> hospitalService.updateBedAvailability(saved.getHospitalId(), 999))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
