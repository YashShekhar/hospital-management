//package dev.yashshekhar.hospitalmanagement;
//
//import dev.yashshekhar.hospitalmanagement.dto.CreateAppointmentRequestDto;
//import dev.yashshekhar.hospitalmanagement.entity.Appointment;
//import dev.yashshekhar.hospitalmanagement.entity.Insurance;
//import dev.yashshekhar.hospitalmanagement.entity.Patient;
//import dev.yashshekhar.hospitalmanagement.service.AppointmentService;
//import dev.yashshekhar.hospitalmanagement.service.InsuranceService;
//import org.junit.jupiter.api.Test;
//import org.modelmapper.ModelMapper;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//@SpringBootTest
//public class InsuranceTests {
//
//    @Autowired
//    private InsuranceService insuranceService;
//
//    @Autowired
//    private AppointmentService appointmentService;
//
//    @Autowired
//    private ModelMapper modelMapper;
//
//    @Test
//    public void testAssignInsuranceToPatient() {
//        Insurance insurance = Insurance.builder()
//                .policyNumber("POL123456")
//                .provider("HealthSecure")
//                .validUntil(LocalDate.of(2030, 12, 31))
//                .build();
//
//        Patient patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
//        System.out.println(patient);
//
//        Patient newPatient = insuranceService.disaccociateInsuranceFromPatient(patient.getId());
//        System.out.println(newPatient);
//    }
//
//    @Test
//    public void testCreateAppointment() {
//        Appointment appointment = Appointment.builder()
//                .appointmentTime(LocalDateTime.of(2025, 11, 1, 14, 0, 0))
//                .reason("Cancer")
//                .build();
//        Appointment newAppointment = appointmentService.createNewAppointment(modelMapper.map(appointment, CreateAppointmentRequestDto.class));
//        System.out.println(newAppointment);
//
//        Appointment updatedAppointment = appointmentService.reassignAppointmentToAnotherDoctor(newAppointment.getId(), 3L);
//        System.out.println(updatedAppointment);
//    }
//
//    @Test
//    public void testDeleteAppointmentWhenPatientDeleted() {
//        appointmentService.deleteAppointmentWhenPatientDeleted();
//    }
//}
