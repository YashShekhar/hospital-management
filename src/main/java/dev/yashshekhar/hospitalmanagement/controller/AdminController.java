package dev.yashshekhar.hospitalmanagement.controller;

import dev.yashshekhar.hospitalmanagement.dto.DoctorResponseDto;
import dev.yashshekhar.hospitalmanagement.dto.OnboardDoctorRequestDto;
import dev.yashshekhar.hospitalmanagement.dto.PatientResponseDto;
import dev.yashshekhar.hospitalmanagement.service.DoctorService;
import dev.yashshekhar.hospitalmanagement.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PatientService patientService;
    private final DoctorService doctorService;

    @GetMapping("/patients")
    public ResponseEntity<List<PatientResponseDto>> getAllPatients(
            @RequestParam(value = "page", defaultValue = "0") Integer pageNumber,
            @RequestParam(value = "size", defaultValue = "10") Integer pageSize
    ) {
        return ResponseEntity.ok(patientService.getAllPatients(pageNumber, pageSize));
    }

    @PostMapping("/onboard-doctor")
    public ResponseEntity<DoctorResponseDto> onboardDoctor(@RequestBody OnboardDoctorRequestDto onboardDoctorRequestDto) {
        return ResponseEntity.created(null).body(doctorService.onboardDoctor(onboardDoctorRequestDto));
    }
}