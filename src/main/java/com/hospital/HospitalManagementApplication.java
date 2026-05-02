package com.hospital;

import com.hospital.entity.Hospital;
import com.hospital.repository.HospitalRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HospitalManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalManagementApplication.class, args);
    }

    /**
     * Seed some sample hospitals on startup for easy testing.
     */
    @Bean
    public CommandLineRunner seedData(HospitalRepository repo) {
        return args -> {
            repo.save(Hospital.builder()
                    .hospitalName("Apollo Hospitals")
                    .address("Jubilee Hills, Road No. 72")
                    .city("Hyderabad")
                    .state("Telangana")
                    .pinCode("500033")
                    .phoneNumber("4023607777")
                    .email("hyderabad@apollohospitals.com")
                    .hospitalType("Private")
                    .totalBeds(550)
                    .availableBeds(120)
                    .specializations("Cardiology,Oncology,Neurology,Orthopedics")
                    .accreditation("NABH, JCI")
                    .website("https://apollohospitals.com")
                    .establishedYear(1988)
                    .isActive(true)
                    .build());

            repo.save(Hospital.builder()
                    .hospitalName("Nizam's Institute of Medical Sciences")
                    .address("Punjagutta")
                    .city("Hyderabad")
                    .state("Telangana")
                    .pinCode("500082")
                    .phoneNumber("4023489000")
                    .email("info@nims.edu.in")
                    .hospitalType("Government")
                    .totalBeds(1200)
                    .availableBeds(300)
                    .specializations("Cardiology,Nephrology,Neurology,Gastroenterology")
                    .accreditation("NABH")
                    .website("https://nims.edu.in")
                    .establishedYear(1974)
                    .isActive(true)
                    .build());

            repo.save(Hospital.builder()
                    .hospitalName("Care Hospitals")
                    .address("Road No. 1, Banjara Hills")
                    .city("Hyderabad")
                    .state("Telangana")
                    .pinCode("500034")
                    .phoneNumber("4030418000")
                    .email("info@carehospitals.com")
                    .hospitalType("Private")
                    .totalBeds(350)
                    .availableBeds(0)
                    .specializations("Oncology,Transplant,Cardiology")
                    .accreditation("NABH")
                    .website("https://carehospitals.com")
                    .establishedYear(1997)
                    .isActive(true)
                    .build());

            repo.save(Hospital.builder()
                    .hospitalName("Government General Hospital")
                    .address("Park Lane, Park Town")
                    .city("Chennai")
                    .state("Tamil Nadu")
                    .pinCode("600003")
                    .phoneNumber("4425301441")
                    .email("admin@gghchennai.gov.in")
                    .hospitalType("Government")
                    .totalBeds(2600)
                    .availableBeds(450)
                    .specializations("General Medicine,Surgery,Pediatrics,Obstetrics")
                    .accreditation("ISO")
                    .website("https://gghchennai.gov.in")
                    .establishedYear(1664)
                    .isActive(true)
                    .build());

            System.out.println("\n========================================");
            System.out.println(" Hospital Management App Started! ");
            System.out.println(" API Base URL : http://localhost:8080/api/hospitals");
            System.out.println(" H2 Console   : http://localhost:8080/h2-console");
            System.out.println("========================================\n");
        };
    }
}
