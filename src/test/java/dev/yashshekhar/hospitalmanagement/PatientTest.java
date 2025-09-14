//package dev.yashshekhar.hospitalmanagement;
//
//import dev.yashshekhar.hospitalmanagement.entity.Appointment;
//import dev.yashshekhar.hospitalmanagement.entity.Patient;
//import dev.yashshekhar.hospitalmanagement.entity.type.BloodGroupType;
//import dev.yashshekhar.hospitalmanagement.entity.type.Gender;
//import dev.yashshekhar.hospitalmanagement.repository.PatientRepository;
//import dev.yashshekhar.hospitalmanagement.service.PatientService;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Sort;
//
//import java.time.LocalDate;
//import java.util.List;
//import java.util.Optional;
//
//@SpringBootTest(properties = {"spring.profiles.active=test"})
//public class PatientTest {
//
//    @Autowired
//    private PatientRepository patientRepository;
//
//
//    @Test
//    public void testPatientRepository() {
////        List<Patient> patients = patientRepository.findAll();
////        System.out.println(patients);
////        Optional<Patient> aaravSharma = patientRepository.findByName("Yash Shekahar");
////        System.out.println(aaravSharma.orElse(null));
////
////        System.out.println(patientRepository.findByBirthDate(LocalDate.of(1990, 5, 10)));
////
////        System.out.println(patientRepository.findByBloodGrout(BloodGroupType.A_POSITIVE));
////
////        List<Object[]> x = patientRepository.countPatientByBloodGroup();
////
////        for(Object[] o: x) {
////            System.out.println(o[0] + " : " + o[1]);
////        }
////
////        System.out.println(patientRepository.updateEmailById("aarav.sharma@example.com", 1L));
////
////        patientRepository.countPatientByBloodGroupWithProjection().forEach(System.out::println);
//
//        List<Patient> allPatients = patientRepository.findAllPatients(PageRequest.of(0, 2, Sort.by("id").descending()));
//        allPatients.forEach(System.out::println);
//    }
//
//    @Test
//    void testListAllNPlusOneProblem() {
////        patientRepository.findAll().forEach(System.out::println);
//        patientRepository.findAllPatientWithAppointments().forEach(System.out::println);
//    }
//}
