package dev.yashshekhar.hospitalmanagement.service;

import dev.yashshekhar.hospitalmanagement.dto.DoctorResponseDto;
import dev.yashshekhar.hospitalmanagement.dto.OnboardDoctorRequestDto;
import dev.yashshekhar.hospitalmanagement.entity.Doctor;
import dev.yashshekhar.hospitalmanagement.entity.User;
import dev.yashshekhar.hospitalmanagement.entity.type.RoleType;
import dev.yashshekhar.hospitalmanagement.repository.DoctorRepository;
import dev.yashshekhar.hospitalmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;

    public List<DoctorResponseDto> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(doctor -> modelMapper.map(doctor, DoctorResponseDto.class))
                .collect(Collectors.toList());
    }


    public DoctorResponseDto onboardDoctor(OnboardDoctorRequestDto onboardDoctorRequestDto) {
        User user = userRepository.findById(onboardDoctorRequestDto.getUserId()).orElseThrow();

        if(doctorRepository.existsById(onboardDoctorRequestDto.getUserId())) {
            throw new IllegalArgumentException("Already a doctor");
        }

        Doctor doctor = Doctor.builder()
                .name(onboardDoctorRequestDto.getName())
                .specialization(onboardDoctorRequestDto.getSpecialization())
                .user(user)
                .build();

        user.getRoles().add(RoleType.DOCTOR);
        return modelMapper.map(doctorRepository.save(doctor), DoctorResponseDto.class);
    }
}
